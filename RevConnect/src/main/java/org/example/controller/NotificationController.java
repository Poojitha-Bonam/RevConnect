package org.example.controller;

import org.example.models.Notification;
import org.example.service.NotificationService;

import java.util.List;
import java.util.Scanner;

public class NotificationController {

    private NotificationService service = new NotificationService();
    private Scanner scanner = new Scanner(System.in);

    public void viewUnread(int userId) {

        List<Notification> list = service.unread(userId);

        if (list.isEmpty()) {
            System.out.println("No unread notifications.");
            return;
        }

        System.out.println("\n--- Unread Notifications ---");
        for (Notification n : list) {
            System.out.println(
                    "ID: " + n.getNotificationId() +
                            " | " + n.getType() +
                            " | " + n.getMessage()
            );
        }
    }

    public void viewAll(int userId) {

        List<Notification> list = service.all(userId);

        for (Notification n : list) {
            System.out.println(
                    "[" + (n.isRead() ? "READ" : "UNREAD") + "] "
                            + n.getMessage()
            );
        }
    }

    public void markAsRead() {

        System.out.print("Enter notification ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        service.markRead(id);
        System.out.println("Notification marked as read.");
    }
}
