package dao;

import entity.Supplier;
import exception.DAOException;

import java.util.List;

public interface SupplierDAO {
    List<Supplier> getAll() throws DAOException;
    void update(Supplier supplier) throws DAOException;
}
