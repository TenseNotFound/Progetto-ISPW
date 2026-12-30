package view;

import bean.OrderBean;
import bean.ReorderRequestBean;

public class BoundaryWarehouseEmployeeMock implements BoundaryWarehouseEmployee{
    public void notifyApproval(ReorderRequestBean request){
        //sono solo finti per far funzionare il controller
    }
    public void notifyOrderResult(OrderBean order){
        //sono solo finti per far funzionare il controller
    }
}
