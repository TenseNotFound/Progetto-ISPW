package bean;

import enumeration.OrderState;
import exception.BeanException;

import java.time.LocalDate;
import java.time.ZoneId;

public class OrderBean {
    private boolean orderConfirmed;
    private final int quantity;
    private final double dueToPay;
    private OrderState orderState;
    private final String productName;
    private final String supplierName;
    private String orderCode;
    private LocalDate deliveryDate;
    private String trackingLink;
    private final String supplierContact;

    public OrderBean(String productName, int quantity, double dueToPay, String supplierName, String supplierContact, OrderState orderState) {
        this.productName = productName;
        this.quantity = quantity;
        this.dueToPay = dueToPay;
        this.supplierName = supplierName;
        this.supplierContact = supplierContact;
        this.orderState = orderState;
        this.orderConfirmed = false;
        this.orderCode = "";
        this.trackingLink = "";
    }

    public void setOrderConfirmed(boolean confirmed){this.orderConfirmed = confirmed;}

    public void setOrderState(OrderState nS) throws BeanException{
        if(nS == null) throw new BeanException("New State cannot be null!");
        this.orderState = nS;
    }

    public void setOrderCode(String code) throws BeanException{
        if(code == null || code.isBlank()) throw new BeanException("Code cannot be blank");
        this.orderCode = code;
    }

    public void setDeliveryDate(LocalDate date) throws BeanException{
        if(date == null || date.isBefore(LocalDate.now(ZoneId.of("Europe/Rome")))) throw new BeanException("The date cannot be null or earlier than today!");
        this.deliveryDate = date;
    }

    public void setTrackingLink(String link) throws BeanException{
        if(link == null || link.isBlank() || (!link.startsWith("http://") && !link.startsWith("https://"))) throw new BeanException("Link cannot be blank or invalid!");
        this.trackingLink = link;
    }

    public String getOrderCode(){return this.orderCode;}

    public LocalDate getDeliveryDate(){return this.deliveryDate;}

    public String getTrackingLink(){return this.trackingLink;}

    public String getSupplierContact(){return this.supplierContact;}

    public OrderState getOrderState(){return this.orderState;}

    public String getProductName(){return this.productName;}

    public String getSupplierName(){return this.supplierName;}

    public boolean getOrderConfirmed(){return this.orderConfirmed;}

    public double getDueToPay(){return this.dueToPay;}

    public int getQuantity(){return this.quantity;}
}
