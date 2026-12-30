package dao;

import entity.ReorderRequest;
import exception.DAOException;

import java.util.List;

public interface ReorderRequestDAO {
    List<ReorderRequest> getAll() throws DAOException;
    void update(ReorderRequest request) throws DAOException;
}
