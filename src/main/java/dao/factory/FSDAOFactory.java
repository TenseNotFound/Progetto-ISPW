package dao.factory;

import dao.*;
import dao.fs.OrderFSDAO;
import dao.fs.ReorderRequestFSDAO;
import dao.fs.SupplierFSDAO;

public class FSDAOFactory extends DAOFactory {

    // un attributo private + un metodo public per la creazine dell'istanza associata
    // non sono static perchè già DAOFactory lo è e visto che questa classe la implementa
    // gli è associata una sola istanza durante tutto il ciclo di vita

    private ReorderRequestDAO reorderRequestDAO;
    private OrderDAO orderDAO;
    private SupplierDAO supplierDAO;

    @Override
    public ReorderRequestDAO createReorderRequestDAO(){
        if(this.reorderRequestDAO == null) this.reorderRequestDAO = new ReorderRequestFSDAO();
        return this.reorderRequestDAO;
    }

    @Override
    public OrderDAO createOrderDAO(){
        if(this.orderDAO == null) this.orderDAO = new OrderFSDAO();
        return this.orderDAO;
    }

    @Override
    public SupplierDAO createSupplierDAO(){
        if(this.supplierDAO == null) this.supplierDAO = new SupplierFSDAO();
        return this.supplierDAO;
    }
}
