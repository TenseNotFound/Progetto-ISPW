package dao;

import entity.ReorderRequest;
import exception.DAOException;

import java.util.ArrayList;
import java.util.List;

public class ReorderRequestDemoDAO implements ReorderRequestDAO{
    @Override
    public List<ReorderRequest> getAll()throws DAOException {
        return new ArrayList<>();
    }

    @Override
    public void update(ReorderRequest request) throws DAOException{
        //sono solo finti per far funzionare il controller
    }
}
