package entity;

import java.util.ArrayList;
import java.util.List;

public class ReorderRequests {
    private final List<ReorderRequest> requests;

    public ReorderRequests(){
        this.requests = new ArrayList<>();
    }

    public ReorderRequests(List<ReorderRequest> request){
        this.requests = (request == null) ? new ArrayList<>(): new ArrayList<>(request);
    }

    public List<ReorderRequest> pendingRequest(){
        List<ReorderRequest> temp = new ArrayList<>();
        for(ReorderRequest item: this.requests) if(item.isPending()) temp.add(item);
        return temp;
    }

    public boolean removePendingRequest(ReorderRequest request){
        if(request == null) return false;
        if(!request.isPending()) return (this.requests.remove(request));
        return false;
    }

    public boolean removePendingRequest(List<ReorderRequest> list){
        if(list==null || list.isEmpty()) return false;
        return (this.requests.removeAll(list));
    }
}
