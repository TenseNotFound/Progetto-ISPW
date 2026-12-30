package view;

import bean.OrderBean;
import bean.SupplierBean;
import enumeration.OperativeState;
import enumeration.OrderState;
import exception.BeanException;

public class BoundarySupplierMock implements BoundarySupplier{
    @Override
    public OrderBean sendOrder(OrderBean order){return new OrderBean("a", 1, 2.0, "a","b", OrderState.IN_PREPARAZIONE);}
    @Override
    public SupplierBean retrieveOperativeState(SupplierBean bean) throws BeanException{
        SupplierBean temp = new SupplierBean("a", "b");
        temp.setOperativeState(OperativeState.DISPONIBILE);
        return temp;
    }

}
