package org.example.service;

import org.example.dao.ConnectionDao;
import org.example.models.UserConnection;

import java.util.List;

public class ConnectionService {

    private ConnectionDao dao = new ConnectionDao();

    public boolean sendRequest(int senderId, int receiverId) {
        return dao.sendRequest(senderId, receiverId);
    }

    public List<UserConnection> getPendingRequests(int userId) {
        return dao.getPendingRequests(userId);
    }

    public boolean accept(int connectionId) {
        return dao.updateStatus(connectionId, "ACCEPTED");
    }

    public boolean reject(int connectionId) {
        return dao.updateStatus(connectionId, "REJECTED");
    }

    public List<UserConnection> getConnections(int userId) {
        return dao.getConnections(userId);
    }

    public boolean removeConnection(int connectionId) {
        return dao.removeConnection(connectionId);
    }
}
