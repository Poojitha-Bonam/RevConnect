package org.example.controller;

import org.example.service.PasswordService;

import java.util.Scanner;

public class PasswordController {

    private final PasswordService service = new PasswordService();
    private final Scanner scanner = new Scanner(System.in);

    // =====================================================
    // FORGOT PASSWORD (NO TOKEN)
    // =====================================================
    public void forgotPassword() {

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter new password: ");
        String newPassword = scanner.nextLine();

        boolean success = service.forgotPassword(email, username, newPassword);

        if (success) {
            System.out.println("Password reset successful! Please login.");
        } else {
            System.out.println("Email or username incorrect.");
        }
    }

    // =====================================================
    // CHANGE PASSWORD (LOGGED-IN USER)
    // =====================================================
    public void changePassword(int userId) {

        System.out.print("Enter old password: ");
        String oldPass = scanner.nextLine();

        System.out.print("Enter new password: ");
        String newPass = scanner.nextLine();

        boolean success = service.changePassword(userId, oldPass, newPass);

        if (success) {
            System.out.println("Password changed successfully!");
        } else {
            System.out.println("Old password incorrect.");
        }
    }
}
