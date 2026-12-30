package dao.demo;

import dao.ReorderRequestDAO;
import entity.ReorderRequest;
import exception.DAOException;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ReorderRequestDemoDAO implements ReorderRequestDAO {

    protected final Map<String, ReorderRequest> cache;

    public ReorderRequestDemoDAO(){
        this.cache = new LinkedHashMap<>();
    }

    protected void convalidRequest(ReorderRequest request) throws DAOException{
        if(request == null || request.getAssociatedProduct().getCode() == null || request.getAssociatedProduct().getCode().isBlank())
            throw new DAOException("Request cannot be null and the releated product must have a code!");
    }

    @Override
    public List<ReorderRequest> getAll()throws DAOException {
        return new ArrayList<>(this.cache.values());
    }

    @Override
    public void update(ReorderRequest request) throws DAOException{
        convalidRequest(request);
        this.cache.put(request.getAssociatedProduct().getCode(), request);
        //sono solo finti per far funzionare il controller
    }
}
