package view;

import bean.OrderBean;
import bean.SupplierBean;
import exception.BeanException;

public interface BoundarySupplier {
    OrderBean sendOrder(OrderBean order);
    SupplierBean retrieveOperativeState(SupplierBean bean) throws BeanException;
}
