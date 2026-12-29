package entity;

import enumeration.RequestState;

import java.util.Objects;

public class ReorderRequest {
    private RequestState requestState;
    private final String requestReason;
    private final int quantity;
    private String refusalReason;
    private Order associatedOrder;
    private final Product associatedProduct;

    public ReorderRequest(String reason, int quantity, Product product){
        this.requestState = RequestState.IN_ATTESA;
        this.requestReason = reason;
        if(quantity<=0){
            throw new IllegalArgumentException("Quantity must be greather than 0!");
        }
        this.quantity = quantity;
        this.associatedProduct = Objects.requireNonNull(product, "Releated product must be not null!");
    }

    public boolean isPending(){
        return (this.requestState == RequestState.IN_ATTESA);
    }

    public void updateRequestState(RequestState ns){
        Objects.requireNonNull(ns, "New state request cannot be null!");
        if(!this.requestState.equals(RequestState.RIFIUTATA)){
            this.requestState = ns;
        }
        //custom exception qua
    }

    public Product getAssociatedProduct(){return this.associatedProduct;}

    public void linkOrder(Order nO){
        Objects.requireNonNull(nO, "New Order must be not null!");
        if(this.requestState!=RequestState.APPROVATA){
            throw new IllegalStateException("Cannot link an order to a non-approved request!");
        }
        if(this.associatedOrder != null) {
            throw new IllegalStateException("This request already got an order placed!");
        }
        this.associatedOrder = nO;
    }

    public void approveRequest(){
        if(this.requestState.equals(RequestState.IN_ATTESA)) this.requestState = RequestState.APPROVATA;
    }

    public void refuseRequest(String reason){
        if(reason != null && this.requestState.equals(RequestState.IN_ATTESA) && !reason.isBlank()) {
            this.refusalReason = reason;
            this.requestState = RequestState.RIFIUTATA;
        }
        // metti eccezioni personalizzate
    }

    // getter for bean
    public String getRefusalReason(){return this.refusalReason;}

    public String getProductName(){return this.associatedProduct.getProductName();}

    public int getQuantity(){return this.quantity;}

    public String getRequestReason(){return this.requestReason;}

    public RequestState getRequestState(){return this.requestState;}
}
