package view.factory;

import config.EnviromentConfiguration;
import enumeration.InterfaceMode;
import view.BoundaryDirector;
import view.BoundaryWarehouseEmployee;

public abstract class BoundaryFactory {

    private static BoundaryFactory instance;

    protected BoundaryFactory(){
    }

    public abstract BoundaryWarehouseEmployee createBoundaryEmployee();

    public static synchronized BoundaryFactory getInstance(){
        if(instance == null) {
            if (EnviromentConfiguration.getInstance().getInterfaceMode() == InterfaceMode.GUI) {
                instance = new BoundaryFactoryGUI();
            } else {
                instance = new BoundaryFactoryCLI();
            }
        }
        return instance;
    }
}
