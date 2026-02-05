package org.example.service;

import org.example.models.User;
import org.example.models.UserRole;
import org.example.dao.UserDao;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordServiceTest {

    private final PasswordService passwordService = new PasswordService();
    private final AuthService authService = new AuthService();
    private final UserDao userDao = new UserDao();

    @Test
    void testForgotPasswordSuccess() {

        String unique = String.valueOf(System.currentTimeMillis());
        String email = "fp_" + unique + "@gmail.com";
        String username = "fpuser_" + unique;
        String oldPass = "Old@123";
        String newPass = "New@123";

        // Register first
        authService.register(email, username, oldPass, UserRole.PERSONAL);

        // Forgot password
        boolean result =
                passwordService.forgotPassword(email, username, newPass);

        assertTrue(result);

        // Login with NEW password should work
        assertNotNull(authService.login(username, newPass));
    }

    @Test
    void testChangePasswordSuccess() {

        String unique = String.valueOf(System.currentTimeMillis());
        String email = "cp_" + unique + "@gmail.com";
        String username = "cpuser_" + unique;
        String oldPass = "Old@123";
        String newPass = "New@456";

        authService.register(email, username, oldPass, UserRole.PERSONAL);

        User user = authService.login(username, oldPass);
        assertNotNull(user);

        boolean changed =
                passwordService.changePassword(user.getId(), oldPass, newPass);

        assertTrue(changed);
        assertNotNull(authService.login(username, newPass));
    }

    @Test
    void testChangePasswordWrongOldPassword() {

        String unique = String.valueOf(System.currentTimeMillis());
        String email = "wrong_" + unique + "@gmail.com";
        String username = "wronguser_" + unique;

        authService.register(email, username, "Correct@123", UserRole.PERSONAL);
        User user = authService.login(username, "Correct@123");

        boolean changed =
                passwordService.changePassword(user.getId(), "WrongOld", "New@123");

        assertFalse(changed);
    }
}
