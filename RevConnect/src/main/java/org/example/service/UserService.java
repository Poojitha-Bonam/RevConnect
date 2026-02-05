package org.example.service;

import org.example.dao.UserDao;
import org.example.models.User;

import java.util.List;

public class UserService {

    private UserDao userDao = new UserDao();

    public List<User> searchUsers(String keyword) {
        return userDao.searchUsers(keyword);
    }

    public User getUserById(int userId) {
        return userDao.getUserById(userId);
    }
}
