package org.example.service;

import org.example.dao.NotificationPreferenceDao;
import org.example.dao.UserDao;
import org.example.models.User;
import org.example.models.UserRole;
import org.example.util.PasswordUtil;

public class AuthService {

    private final UserDao userDao = new UserDao();
    private final NotificationPreferenceDao prefDao =
            new NotificationPreferenceDao();

    // =====================================================
    // REGISTER USER + INIT NOTIFICATION PREFERENCES
    // =====================================================
    public boolean register(String email,
                            String username,
                            String password,
                            UserRole role) {
        if (role == null) {
            role = UserRole.PERSONAL; // default
        }

        User user = new User();
        user.setEmail(email);
        user.setUsername(username);
        // BCrypt Hashing Password
        String hashedPassword = PasswordUtil.hashPassword(password);
        user.setPassword(hashedPassword);
        user.setRole(role);

        // save user
        boolean created = userDao.register(user);

        if (created) {
            // fetch userId after insert
            int userId = userDao.getUserIdByUsername(username);

            // create default notification preferences
            createDefaultPreferences(userId);
        }

        return created;
    }

    // =====================================================
    // LOGIN
    // =====================================================
    public User login(String input, String password) {

        User user = userDao.findByUsernameOrEmail(input);

        if (user != null &&
                PasswordUtil.verifyPassword(password, user.getPassword())) {
            return user;
        }
        return null;
    }


    // =====================================================
    // DEFAULT NOTIFICATION PREFERENCES
    // =====================================================
    private void createDefaultPreferences(int userId) {

        String[] types = {"LIKE", "COMMENT", "FOLLOW", "CONNECTION"};

        for (String type : types) {
            prefDao.create(userId, type, true);
        }
    }
}
