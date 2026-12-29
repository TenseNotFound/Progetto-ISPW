package entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class OrderLog {
    private final List<Order> order;

    public OrderLog(){
        this.order = new ArrayList<>();
    }

    public OrderLog(List<Order> list){
        this.order = (list == null) ? new ArrayList<>() : new ArrayList<>(list);
    }

    public void recordOrder(Order order){
        Objects.requireNonNull(order, "Cannot add a null order!");
        this.order.add(order);
    }

    public void removeOrder(Order order){
        Objects.requireNonNull(order, "Cannot remove a null order!");
        this.order.remove(order);
    }
}
