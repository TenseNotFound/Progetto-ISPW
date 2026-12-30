package dao.demo;

import dao.SupplierDAO;
import entity.Supplier;
import exception.DAOException;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SupplierDemoDAO implements SupplierDAO {

    protected final Map<String, Supplier> cache;

    public SupplierDemoDAO(){
        this.cache = new LinkedHashMap<>();
    }

    protected void convalidSupplier(Supplier supplier) throws DAOException{
        if(supplier == null || supplier.getSupplierName() == null || supplier.getSupplierName().isBlank()) throw new DAOException("Supplier cannot be null ad must have a name!");
    }

    @Override
    public List<Supplier> getAll() throws DAOException {
        return new ArrayList<>(this.cache.values());
    }

    @Override
    public void update(Supplier supplier) throws DAOException{
        convalidSupplier(supplier);
        this.cache.put(supplier.getSupplierName(), supplier);
    }
}
