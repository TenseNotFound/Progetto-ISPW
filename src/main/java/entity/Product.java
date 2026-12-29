package entity;

import java.time.LocalDate; // mi serve per la scadenza,rappresenta una data
import java.util.Objects; // contiene piccoli metodi di utilita, in particolare usero requireNonNull
import enumeration.ProductState;

public class Product {
    private final String code;
    private final String productName;
    private ProductState productState;
    private double price;
    private int stock;
    private final LocalDate expiryDate; // null se il prodotto non scade

    public Product(String code, String name, double price, int amount, LocalDate expiryDate){
        this.code = Objects.requireNonNull(code, "Code must be not null!");
        this.expiryDate = expiryDate;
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

    public void setPrice(double newPrice){
        if(!isValidPrice(newPrice)) throw new IllegalArgumentException("Price must be greater than 0!");
        this.price = newPrice;
    }

    public static boolean isValidPrice(double price){ return Double.isFinite(price) && price > 0;} // Double.isFinite(price): scarta i valori che non sono numeri normali, come l'infinito.

    public String getCode(){ return this.code;} // il controller lo confronta con il codice scritto dal Direttore,per trovare il prodotto giusto.

    public LocalDate getExpiryDate(){ return this.expiryDate;}

    public String getProductName(){ return this.productName;}
}

