package entity;

import enumeration.ProductState;

public class Product {
    private final String productName;
    private ProductState productState;
    private final double price;
    private int stock;

    public Product(String name, double price, int amount){
        this.productName = name;
        this.price = price;
        this.stock = amount;
        this.productState = (amount > 0) ? ProductState.DISPONIBILE : ProductState.NON_DISPONIBILE;
    }

    public double calculateAmount(int quantity) {
        if(quantity<=0){
            throw new IllegalArgumentException("Quantity must be greather than 0!");
        }
        return this.price*quantity;
    }

    public void increaseStock(int n){
        if(n<=0) throw new IllegalArgumentException("Quantity to be added must be greather than 0");
        this.stock+=n;
    }

    public ProductState gatherState(){ return this.productState;}

    public void updateProductState(ProductState newState){ this.productState = newState;}

    public int stock(){ return this.stock;}

    public double price(){ return this.price;}

    public String getProductName(){ return this.productName;}
}
