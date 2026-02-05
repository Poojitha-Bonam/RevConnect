package org.example.service;

import org.example.models.User;
import org.example.models.UserRole;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {

    private final AuthService authService = new AuthService();

    @Test
    void testRegisterAndLoginSuccess() {

        String unique = String.valueOf(System.currentTimeMillis());
        String email = "auth_" + unique + "@gmail.com";
        String username = "authuser_" + unique;
        String password = "Test@123";

        // ✅ Register user (plain password)
        boolean registered = authService.register(
                email,
                username,
                password,
                UserRole.PERSONAL
        );

        assertTrue(registered);

        // ✅ Login with same credentials
        User loggedInUser = authService.login(username, password);

        assertNotNull(loggedInUser);
        assertEquals(username, loggedInUser.getUsername());
        assertEquals(email, loggedInUser.getEmail());
    }

    @Test
    void testLoginWithWrongPassword() {

        String unique = String.valueOf(System.currentTimeMillis());

        authService.register(
                "wrong_" + unique + "@gmail.com",
                "wronguser_" + unique,
                "Correct@123",
                UserRole.PERSONAL
        );

        // ❌ Wrong password
        User user = authService.login(
                "wronguser_" + unique,
                "WrongPassword"
        );

        assertNull(user);
    }

    @Test
    void testLoginWithNonExistingUser() {

        User user = authService.login(
                "doesnotexist",
                "nope"
        );

        assertNull(user);
    }
}
