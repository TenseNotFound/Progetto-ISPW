package controller;

import bean.OrderBean;
import bean.ReorderRequestBean;
import bean.SupplierBean;
import dao.*;
import dao.factory.DAOFactory;
import entity.*;
import enumeration.OrderState;
import enumeration.RequestState;
import exception.*;
import view.*;
import view.factory.BoundaryFactory;

import java.util.ArrayList;
import java.util.List;

public class ApproveReorderController {

    private final ReorderRequestDAO rq;
    private final SupplierDAO supplierDAO;
    private final OrderDAO orderDAO;
    private final LoginController login;
    private final BoundarySupplier supplier;
    private final BoundaryWarehouseEmployee employee;
    private final BoundaryPaymentMethod payment;

    public ApproveReorderController(){
        this.rq = DAOFactory.getInstance().createReorderRequestDAO();
        this.login = new LoginController();
        this.supplier = new BoundarySupplierMock();
        this.supplierDAO = DAOFactory.getInstance().createSupplierDAO();
        this.orderDAO = DAOFactory.getInstance().createOrderDAO();
        this.employee = BoundaryFactory.getInstance().createBoundaryEmployee();
        this.payment = new BoundaryPaymentMethodMock();
    }

    private void checkLogin() throws ControllerException{
        if(!this.login.isDirectorLogged()) throw  new ControllerException("Access denied for this use case");
    }

    private ReorderRequests retrieveRequest() throws DAOException{
        return new ReorderRequests(this.rq.getAll());
    }

    private OrderLog retrieveOrders() throws DAOException{
        return new OrderLog(orderDAO.getAll());
    }

    public List<ReorderRequestBean> loadPendingRequest() throws ControllerException {
        checkLogin();
        List<ReorderRequestBean> temp = new ArrayList<>();
        try{
            ReorderRequests requests = retrieveRequest();
            List<ReorderRequest> pending = requests.pendingRequest();

            for(ReorderRequest r: pending){
                temp.add(new ReorderRequestBean(r.getProductName(), r.getQuantity(), r.getRequestReason(), r.getRequestState()));
            }
            return temp;
        } catch (DAOException e){
            throw new ControllerException("Failed loading pending request "+e.getMessage(), e);
        }
    }

    private Supplier findFirstAvailableSupplier(List<Supplier> suppliers) throws BeanException, DAOException {
        for(Supplier s: suppliers){
            SupplierBean requestBean = new SupplierBean(s.getSupplierName(), s.getPreferredContact());
            SupplierBean updatedBean = this.supplier.retrieveOperativeState(requestBean);
            if (updatedBean != null && updatedBean.getOperativeState() != null) {
                s.updateOperativeState(updatedBean.getOperativeState());
                this.supplierDAO.update(s);
                if (s.isAvailable()) return s;
            }
        }
        return null;
    }

    private ReorderRequest findApprovedReorderRequest(OrderBean order) throws DAOException, ControllerException{
        List<ReorderRequest> temp = this.rq.getAll();
        for(ReorderRequest r: temp) if(r.getRequestState() == RequestState.APPROVATA && r.getProductName().equals(order.getProductName()) && r.getQuantity() == order.getQuantity()) return r;
        throw new ControllerException("Cannot find approved request in persistency!");
    }

    private ReorderRequest findRealRequest(ReorderRequestBean request) throws DAOException{
        ReorderRequest realRequest = null;
        List<ReorderRequest> reorderRequests = this.rq.getAll();
        for(ReorderRequest r: reorderRequests){
            if(r.isPending() && r.getProductName().equals(request.getProductName()) && r.getQuantity() == request.getQuantity()) {
                realRequest = r;
                return  realRequest;
            }
        }
        return realRequest;
    }

    private Supplier findSupplierByName(String name) throws DAOException, ControllerException{
        List<Supplier> temp = this.supplierDAO.getAll();
        for(Supplier s: temp) if (s.getSupplierName().equals(name)) return s;
        throw new ControllerException("Cannot find supplier by name");
    }

    public OrderBean validationRequest(ReorderRequestBean request) throws ControllerException, NoSupplierAvailableException{
        checkLogin();
        if(request == null) throw new ControllerException("Request cannot be null");
        try{
            ReorderRequest selectedRequest= findRealRequest(request);
            if(selectedRequest == null) throw new ControllerException("Could not find real request from persistency");

            if(!request.getRefusalReason().isEmpty()){
                selectedRequest.refuseRequest(request.getRefusalReason());
                this.rq.update(selectedRequest);
                throw new ControllerException("Request rejected by Director");
            }

            List<Supplier> suppliers = this.supplierDAO.getAll();
            Supplier availableSupplier = findFirstAvailableSupplier(suppliers);
            if(availableSupplier == null){
                selectedRequest.updateRequestState(RequestState.IN_ATTESA_FORNITORE);
                this.rq.update(selectedRequest);
                throw new NoSupplierAvailableException("No supplier available found form well know suppliers!");
            }

            selectedRequest.approveRequest();
            this.rq.update(selectedRequest);
            request.setRequestState(selectedRequest.getRequestState());
            this.employee.notifyApproval(request);
            
            return new OrderBean(selectedRequest.getProductName(), selectedRequest.getQuantity(), selectedRequest.getAssociatedProduct().calculateAmount(selectedRequest.getQuantity()),availableSupplier.getSupplierName(),availableSupplier.getPreferredContact(), OrderState.IN_PREPARAZIONE);

            } catch (DAOException e) {
            throw new ControllerException("Fatal error retrieving supplier information from persistency "+e.getMessage(), e);
        } catch (BeanException e) {
            throw new ControllerException("Error retrieving information from supplier "+e.getMessage(), e);
        }
    }

    public OrderBean confirmOrder(OrderBean order) throws ControllerException, PaymentException {
        checkLogin();
        if(order == null) throw new ControllerException("Order cannot be null!");
        try{
            ReorderRequest request = findApprovedReorderRequest(order);
            Supplier supplier1 = findSupplierByName(order.getSupplierName());
            Product product = request.getAssociatedProduct();
            Order orderN = new Order(product, supplier1, request.getQuantity());

            if(!order.getOrderConfirmed()){
                orderN.updateState(OrderState.RIFIUTATO);
                request.updateRequestState(RequestState.DA_RIVEDERE);
                this.rq.update(request);
                order.setOrderState(orderN.getOrderState());
                this.employee.notifyOrderResult(order);
                return order;
            } else {
                if(this.payment.payOrder(order)){

                    OrderBean supplierResponse = this.supplier.sendOrder(order);
                    if(supplierResponse == null) throw new ControllerException("No response received from supplier");
                    if(!supplierResponse.getOrderConfirmed()){
                        orderN.updateState(OrderState.RIFIUTATO);
                        request.updateRequestState(RequestState.DA_RIVEDERE);
                        this.rq.update(request);

                        supplierResponse.setOrderState(orderN.getOrderState());
                        this.employee.notifyOrderResult(supplierResponse);
                        return supplierResponse;
                    }

                    orderN.updateState(OrderState.EMESSO);
                    orderN.recordOrderDetails(supplierResponse.getOrderCode(), supplierResponse.getDeliveryDate(), supplierResponse.getTrackingLink());

                    OrderLog log = retrieveOrders();
                    log.recordOrder(orderN);
                    this.orderDAO.saveOrder(orderN);
                    request.linkOrder(orderN);
                    request.updateRequestState(RequestState.ORDINATA);
                    ReorderRequests requests = retrieveRequest();
                    requests.removePendingRequest(request);
                    this.rq.update(request);
                    supplierResponse.setOrderState(orderN.getOrderState());
                    this.employee.notifyOrderResult(supplierResponse);
                    return supplierResponse;

                } else{
                    orderN.updateState(OrderState.PAGAMENTO_FALLITO);
                    throw new PaymentException("Payment Order Failure");
                }
            }
        } catch (DAOException e) {
            throw new ControllerException("Fatal error from persistency "+e.getMessage(), e);
        } catch (BeanException e) {
            throw new ControllerException("Error updating order state " + e.getMessage(), e);
        }
    }
}
