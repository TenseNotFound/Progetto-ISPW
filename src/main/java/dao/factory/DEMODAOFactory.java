package dao.factory;

import dao.*;
import dao.demo.OrderDemoDAO;
import dao.demo.ReorderRequestDemoDAO;
import dao.demo.SupplierDemoDAO;

public class DEMODAOFactory extends DAOFactory {

    // un attributo private + un metodo public per la creazine dell'istanza associata
    // non sono static perchè già DAOFactory lo è e visto che questa classe la implementa
    // gli è associata una sola istanza durante tutto il ciclo di vita
    private ReorderRequestDAO reorderRequestDAO;
    private OrderDAO orderDAO;
    private SupplierDAO supplierDAO;

    @Override
    public ReorderRequestDAO createReorderRequestDAO(){
        if(this.reorderRequestDAO == null) this.reorderRequestDAO = new ReorderRequestDemoDAO();
        return this.reorderRequestDAO;
    }

    @Override
    public OrderDAO createOrderDAO(){
        if(this.orderDAO == null) this.orderDAO = new OrderDemoDAO();
        return this.orderDAO;
    }

    @Override
    public SupplierDAO createSupplierDAO(){
        if(this.supplierDAO == null) this.supplierDAO = new SupplierDemoDAO();
        return this.supplierDAO;
    }
}
