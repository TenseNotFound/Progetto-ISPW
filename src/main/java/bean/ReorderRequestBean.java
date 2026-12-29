package bean;

import enumeration.RequestState;
import exception.BeanException;

public class ReorderRequestBean {
    private String refusalReason;
    private final String productName;
    private final int quantity;
    private final String requestReason;
    private RequestState requestState;

    public ReorderRequestBean(String productName, int quantity, String requestReason, RequestState requestState) {
        this.productName = productName;
        this.quantity = quantity;
        this.requestReason = requestReason;
        this.requestState = requestState;
        this.refusalReason = "";
    }

    public void setRefusalReason(String reason) throws BeanException{
        if(reason == null || reason.isBlank()) throw new BeanException("Reason cannot be blank!");
        this.refusalReason = reason;
    }

    public void setRequestState(RequestState nS) throws BeanException{
        if(nS == null) throw new BeanException("Request state cannot be null!");
        this.requestState = nS;
    }

    public String getProductName(){return this.productName;}

    public String getRefusalReason(){return this.refusalReason;}

    public int getQuantity(){return this.quantity;}

    public String getRequestReason(){return this.requestReason;}

    public RequestState getRequestState(){return this.requestState;}


}
