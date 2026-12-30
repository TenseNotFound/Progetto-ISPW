package dao;

import entity.Order;
import exception.DAOException;

import java.util.List;

public interface OrderDAO {
    List<Order> getAll() throws DAOException;
    void update(Order order) throws DAOException;
    void update(List<Order> orders) throws DAOException;
    boolean saveOrder(Order order) throws DAOException;
}
