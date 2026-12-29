package entity;

import enumeration.OperativeState;

public class Supplier {
    private OperativeState operativeState;
    private final String name;
    private final String preferedContact;

    public Supplier(String name, String contact, OperativeState state){
        this.name = name;
        this.preferedContact = contact;
        this.operativeState = state;
    }

    public boolean isAvailable(){return (this.operativeState == OperativeState.DISPONIBILE);}

    public void updateOperativeState(OperativeState newState){this.operativeState = newState;}

    //getter for bean
    public String getSupplierName(){return this.name;}

    public String getPreferredContact(){return this.preferedContact;}
}
