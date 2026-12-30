package view;

import bean.OrderBean;
import bean.ReorderRequestBean;

public interface BoundaryWarehouseEmployee {
    void notifyApproval(ReorderRequestBean request);
    void notifyOrderResult(OrderBean order);
}
