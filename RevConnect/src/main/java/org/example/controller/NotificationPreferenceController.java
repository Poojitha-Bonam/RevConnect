package org.example.controller;

import org.example.service.NotificationPreferenceService;

import java.util.Scanner;

public class NotificationPreferenceController {

    private NotificationPreferenceService service = new NotificationPreferenceService();
    private Scanner scanner = new Scanner(System.in);

    public void managePreferences(int userId) {

        boolean back = false;

        while (!back) {

            System.out.println("\n--- Notification Preferences ---");
            System.out.println("1. Enable Notifications");
            System.out.println("2. Disable Notifications");
            System.out.println("3. Back");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> update(userId, true);
                case 2 -> update(userId, false);
                case 3 -> back = true;
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private void update(int userId, boolean enable) {

        System.out.println("""
            Select Notification Type:
            1. LIKE
            2. COMMENT
            3. FOLLOW
            4. CONNECTION_REQUEST
            5. CONNECTION_ACCEPTED
        """);

        int typeChoice = scanner.nextInt();
        scanner.nextLine();

        String type = switch (typeChoice) {
            case 1 -> "LIKE";
            case 2 -> "COMMENT";
            case 3 -> "FOLLOW";
            case 4 -> "CONNECTION_REQUEST";
            case 5 -> "CONNECTION_ACCEPTED";
            default -> null;
        };

        if (type == null) {
            System.out.println("Invalid type!");
            return;
        }

        boolean result = enable
                ? service.enable(userId, type)
                : service.disable(userId, type);

        System.out.println(result
                ? "Preference updated successfully."
                : "Failed to update preference.");
    }
}
