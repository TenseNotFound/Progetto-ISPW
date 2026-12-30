package dao.factory;

import config.EnviromentConfiguration;
import dao.*;

public abstract class DAOFactory {

    private static DAOFactory instance;

    // per ogni nuovo DAO che inserisci qui segui questo schema
    // questi metodi sono implementati dalle altre 3 factory
    // dentro queste factory poi fai la create dell'interfaccia
    // corrispondente
    public abstract ReorderRequestDAO createReorderRequestDAO();
    public abstract OrderDAO createOrderDAO();
    public abstract SupplierDAO createSupplierDAO();

    protected DAOFactory(){}

    public static synchronized DAOFactory getInstance(){
        if(instance == null) {
            switch(EnviromentConfiguration.getInstance().getDaoMode()){
                case DB -> instance = new JDBCDAOFactory();
                case FS -> instance = new FSDAOFactory();
                default -> instance = new DEMODAOFactory();
            }
        }
        return instance;
    }
}
