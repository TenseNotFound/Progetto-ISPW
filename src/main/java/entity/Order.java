package entity;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Objects;

import enumeration.OrderState;

public class Order {
    private final LocalDate creationDate;
    private LocalDate deliveryDate;
    private final double amount;
    private OrderState orderState;
    private String orderCode;
    private String trackingLink;
    private final int quantity;
    private final Product orderedProduct;
    private final Supplier relatedSupplier;

    public Order(Product product, Supplier supplier, LocalDate creation, int quantity){
        this.orderedProduct = Objects.requireNonNull(product, "Product must be not null!");
        this.amount = this.orderedProduct.calculateAmount(quantity);
        this.creationDate = Objects.requireNonNull(creation,"Creation date must be not null!");
        this.orderState = OrderState.IN_PREPARAZIONE;
        this.relatedSupplier = Objects.requireNonNull(supplier, "Supplier must be not null!");
        this.quantity = quantity;
    }

    public Order(Product product, Supplier supplier, int quantity){
        this(product, supplier, LocalDate.now(ZoneId.of("Europe/Rome")), quantity);
    }

    public void recordOrderDetails(String code, LocalDate deliveryDate, String link){
        if(deliveryDate == null || deliveryDate.isBefore(this.creationDate)) throw new IllegalArgumentException("Delivery date must be greater than creation day "+this.creationDate);
        this.deliveryDate = deliveryDate;
        if(code == null || code.isBlank()) throw new IllegalArgumentException("Code must be not null!");// new exception
        else this.orderCode = code;
        this.trackingLink = link;
        updateState(OrderState.IN_CONSEGNA);
    }

    public void updateState(OrderState newState){ this.orderState = Objects.requireNonNull(newState, "New State must be not null!");}

    public void updateDeliveryDate(LocalDate newDate){
        Objects.requireNonNull(newDate, "Delivery date must be not null!");
        if(newDate.isBefore(this.creationDate)) throw new IllegalArgumentException("Delivery date must be greater than creation date"+this.creationDate+"!");
        this.deliveryDate = newDate;
    }

    // getter for bean

    public int getQuantity(){return this.quantity;}

    public boolean isOrderConfirmed(){return (this.orderState == OrderState.EMESSO || this.orderState == OrderState.IN_CONSEGNA || this.orderState == OrderState.CONSEGNATO);}

    public double getAmount(){return this.amount;}

    public OrderState getOrderState(){return this.orderState;}

    public LocalDate getDeliveryDate(){return this.deliveryDate;}

    public String getTrackingLink(){return this.trackingLink;}

    public String getOrderCode(){return this.orderCode;}

    public String getSupplierName(){return this.relatedSupplier.getSupplierName();}

    public String getSupplierContact(){return this.relatedSupplier.getPreferredContact();}

    public String getOrderedProductName(){return this.orderedProduct.getProductName();}

}