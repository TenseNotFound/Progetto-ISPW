package view.factory;

import view.BoundaryWarehouseEmployee;
import view.cli.BoundaryWarehouseEmployeeCLI;

public class BoundaryFactoryCLI extends BoundaryFactory{

    public BoundaryWarehouseEmployee createBoundaryEmployee(){
        return new BoundaryWarehouseEmployeeCLI();
    }

}
