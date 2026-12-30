package dao.factory;

import dao.jdbc.OrderJDBCDAO;
import dao.jdbc.ReorderRequestJDBCDAO;
import dao.jdbc.SupplierJDBCDAO;
import dao.OrderDAO;
import dao.ReorderRequestDAO;
import dao.SupplierDAO;

public class JDBCDAOFactory extends DAOFactory {

    // un attributo private + un metodo public per la creazine dell'istanza associata
    // non sono static perchè già DAOFactory lo è e visto che questa classe la implementa
    // gli è associata una sola istanza durante tutto il ciclo di vita

    private ReorderRequestDAO reorderRequestDAO;
    private OrderDAO orderDAO;
    private SupplierDAO supplierDAO;

    @Override
    public ReorderRequestDAO createReorderRequestDAO(){
        if(this.reorderRequestDAO == null) this.reorderRequestDAO = new ReorderRequestJDBCDAO();
        return this.reorderRequestDAO;
    }

    @Override
    public OrderDAO createOrderDAO(){
        if(this.orderDAO == null) this.orderDAO = new OrderJDBCDAO();
        return this.orderDAO;
    }

    @Override
    public SupplierDAO createSupplierDAO(){
        if(this.supplierDAO == null) this.supplierDAO = new SupplierJDBCDAO();
        return this.supplierDAO;
    }
}
