package org.example.controller;

import org.example.models.User;
import org.example.models.UserRole;
import org.example.service.AuthService;

import java.util.Scanner;

public class AuthController {

    private Scanner scanner = new Scanner(System.in);
    private AuthService authService = new AuthService();

    // =========================
    // USER REGISTRATION
    // =========================
    public void register() {

        System.out.println("\n--- User Registration ---");

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        // ROLE SELECTION
        System.out.println("Select Account Type:");
        System.out.println("1. Personal User");
        System.out.println("2. Business User");
        System.out.print("Enter choice: ");

        int roleChoice = scanner.nextInt();
        scanner.nextLine();

        UserRole role = (roleChoice == 2)
                ? UserRole.BUSINESS
                : UserRole.PERSONAL;

        boolean result = authService.register(email, username, password, role);

        if (result) {
            System.out.println("User registered successfully as " + role + "!");
        } else {
            System.out.println("Registration failed!");
        }
    }

    // =========================
    // USER LOGIN
    // =========================
    public User login() {

        System.out.println("\n--- User Login ---");

        System.out.print("Enter username or email: ");
        String input = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User user = authService.login(input, password);

        if (user != null) {
            System.out.println(
                    "Login successful! Welcome "
                            + user.getUsername()
                            + " (" + user.getRole() + ")"
            );
            return user;
        } else {
            System.out.println("Invalid username/email or password!");
            return null;
        }
    }
}