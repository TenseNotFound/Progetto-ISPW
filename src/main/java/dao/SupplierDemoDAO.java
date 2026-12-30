package dao;

import entity.Supplier;
import exception.DAOException;

import java.util.ArrayList;
import java.util.List;

public class SupplierDemoDAO implements SupplierDAO{
    @Override
    public List<Supplier> getAll() throws DAOException {
        return new ArrayList<>();
    }

    @Override
    public void update(Supplier supplier) throws DAOException{
        //sono solo finti per far funzionare il controller
    }
}
