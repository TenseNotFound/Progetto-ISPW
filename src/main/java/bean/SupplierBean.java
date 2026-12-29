package bean;

import enumeration.OperativeState;
import exception.BeanException;

public class SupplierBean {
    private OperativeState operativeState;
    private final String name;
    private final String preferredContact;

    public SupplierBean(String name, String preferredContact){
        this.name = name;
        this.preferredContact = preferredContact;
    }

    public String getName() {
        return this.name;
    }

    public String getPreferredContact() {
        return this.preferredContact;
    }

    public OperativeState getOperativeState() {
        return this.operativeState;
    }
    public void setOperativeState(OperativeState state) throws BeanException {
        if (state == null) {
            throw new BeanException("Operative state cannot be null!");
        }
        this.operativeState = state;
    }
}
