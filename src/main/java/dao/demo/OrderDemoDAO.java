package dao.demo;

import dao.OrderDAO;
import entity.Order;
import exception.DAOException;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OrderDemoDAO implements OrderDAO {

    protected final Map<String, Order> cache;

    public OrderDemoDAO(){
        this.cache = new LinkedHashMap<>();
    }

    protected void convalidOrder(Order order) throws DAOException{
        if(order == null ||order.getOrderCode() == null || order.getOrderCode().isBlank()) throw new DAOException("Order cannot be null and order must have a code!");
    }

    @Override
    public List<Order> getAll() throws DAOException{
        return new ArrayList<>(this.cache.values());
    }

    @Override
    public void update(Order order) throws DAOException{
        convalidOrder(order);
        this.cache.put(order.getOrderCode(), order);
    }

    @Override
    public boolean saveOrder(Order order) throws DAOException{
        convalidOrder(order);
        this.cache.put(order.getOrderCode(), order);
        return true;
    }

    @Override
    public void update(List<Order> orders) throws DAOException{
        for(Order o: orders){
            convalidOrder(o);
            this.cache.put(o.getOrderCode(), o);
        }
    }
}
