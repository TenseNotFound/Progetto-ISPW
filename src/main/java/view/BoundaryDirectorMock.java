package view;

import bean.OrderBean;
import bean.ReorderRequestBean;
import enumeration.RequestState;

import java.util.List;

public class BoundaryDirectorMock implements BoundaryDirector{
    public void showRequest(List<ReorderRequestBean> requests){
        //sono solo finti per far funzionare il controller
    }
    public ReorderRequestBean selectRequest(ReorderRequestBean request){return new ReorderRequestBean("a",1,"b", RequestState.IN_ATTESA);}
    public boolean confirmData(OrderBean orderBean){return true;}
    public void showOrderDetails(OrderBean order){
        //sono solo finti per far funzionare il controller
    }
    public void showRequestResult(ReorderRequestBean rq){
        //sono solo finti per far funzionare il controller
    }
}
