package org.example.controller;

import org.example.models.UserConnection;
import org.example.service.ConnectionService;

import java.util.List;
import java.util.Scanner;

public class ConnectionController {

    private ConnectionService service = new ConnectionService();
    private Scanner scanner = new Scanner(System.in);

    public void sendRequest(int userId) {

        System.out.print("Enter user ID to connect: ");
        int targetId = scanner.nextInt();
        scanner.nextLine();

        System.out.println(service.sendRequest(userId, targetId)
                ? "Connection request sent."
                : "Request failed.");
    }

    public void viewPending(int userId) {

        List<UserConnection> list = service.getPendingRequests(userId);

        if (list.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        for (UserConnection c : list) {
            System.out.println("Connection ID: " + c.getConnectionId()
                    + " | From User: " + c.getSenderId());
        }
    }

    public void acceptReject(boolean accept) {

        System.out.print("Enter connection ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean result = accept
                ? service.accept(id)
                : service.reject(id);

        System.out.println(result ? "Updated successfully." : "Operation failed.");
    }

    public void viewConnections(int userId) {

        List<UserConnection> list = service.getConnections(userId);

        if (list.isEmpty()) {
            System.out.println("No connections found.");
            return;
        }

        for (UserConnection c : list) {
            int otherUser = c.getSenderId() == userId
                    ? c.getReceiverId()
                    : c.getSenderId();
            System.out.println("Connected with User ID: " + otherUser);
        }
    }

    public void removeConnection() {

        System.out.print("Enter connection ID to remove: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.println(service.removeConnection(id)
                ? "Connection removed."
                : "Failed to remove connection.");
    }
}
