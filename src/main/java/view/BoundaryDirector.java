package view;

import bean.OrderBean;
import bean.ReorderRequestBean;
import java.util.List;

public interface BoundaryDirector {
    void showRequest(List<ReorderRequestBean> requests);
    ReorderRequestBean selectRequest(ReorderRequestBean request);
    boolean confirmData(OrderBean orderBean);
    void showOrderDetails(OrderBean order);
    void showRequestResult(ReorderRequestBean rq);

}
