package view;

import bean.OrderBean;

public interface BoundaryPaymentMethod {
    boolean payOrder(OrderBean order);
}
