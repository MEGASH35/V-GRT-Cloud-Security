package service;

import java.util.List;

import dao.RequestDAO;
import model.AccessRequest;

public class RequestService {

    private final RequestDAO requestDAO;

    public RequestService() {
        requestDAO = new RequestDAO();
    }

    // Save Access Request
    public boolean saveRequest(AccessRequest request) {
        return requestDAO.saveRequest(request);
    }

    // Alias for compatibility with older servlets
    public boolean addRequest(AccessRequest request) {
        return requestDAO.saveRequest(request);
    }

    // Get Request by ID
    public AccessRequest getRequestById(int id) {
        return requestDAO.getRequestById(id);
    }

    // Get All Requests
    public List<AccessRequest> getAllRequests() {
        return requestDAO.getAllRequests();
    }

    // Approve Request
    public boolean approveRequest(int id) {
        return requestDAO.approveRequest(id);
    }

    // Reject Request
    public boolean rejectRequest(int id) {
        return requestDAO.rejectRequest(id);
    }

    // Delete Request
    public boolean deleteRequest(int id) {
        return requestDAO.deleteRequest(id);
    }

    // Check if Request Exists
    public boolean requestExists(int id) {
        return getRequestById(id) != null;
    }

    // Count Total Requests
    public int getRequestCount() {
        List<AccessRequest> requests = getAllRequests();
        return requests == null ? 0 : requests.size();
    }
}