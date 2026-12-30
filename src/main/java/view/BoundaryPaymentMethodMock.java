package view;

import bean.OrderBean;

public class BoundaryPaymentMethodMock implements BoundaryPaymentMethod{
    @Override
    public boolean payOrder(OrderBean order){
        return order != null && order.getDueToPay() > 0;
    }
}
