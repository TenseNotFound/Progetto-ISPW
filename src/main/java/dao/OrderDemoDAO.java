package dao;

import entity.Order;
import exception.DAOException;

import java.util.ArrayList;
import java.util.List;

public class OrderDemoDAO implements OrderDAO{

    @Override
    public List<Order> getAll() throws DAOException{
        return new ArrayList<>();
    }

    @Override
    public void update(Order order) throws DAOException{
        //sono solo finti per far funzionare il controller
    }

    @Override
    public boolean saveOrder(Order order) throws DAOException{
        return true;
    }

    @Override
    public void update(List<Order> orders) throws DAOException{
        //sono solo finti per far funzionare il controller
    }
}
