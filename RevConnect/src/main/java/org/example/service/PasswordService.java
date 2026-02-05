package org.example.service;

import org.example.dao.UserDao;
import org.example.models.User;
import org.example.util.PasswordUtil;

public class PasswordService {

    private final UserDao userDao = new UserDao();

    // =====================================================
    // FORGOT PASSWORD (EMAIL + USERNAME)
    // =====================================================
    public boolean forgotPassword(String email, String username, String newPassword) {

        User user = userDao.findByEmailAndUsername(email, username);
        if (user == null) return false;

        String hashed = PasswordUtil.hashPassword(newPassword);
        return userDao.updatePassword(user.getId(), hashed);
    }

    // =====================================================
    // CHANGE PASSWORD (LOGGED-IN)
    // =====================================================
    public boolean changePassword(int userId, String oldPass, String newPass) {

        User user = userDao.getUserByIdWithPassword(userId);
        if (user == null) return false;

        if (!PasswordUtil.verifyPassword(oldPass, user.getPassword())) {
            return false;
        }

        String hashed = PasswordUtil.hashPassword(newPass);
        return userDao.updatePassword(userId, hashed);
    }
}
