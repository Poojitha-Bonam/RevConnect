package org.example.dao;

import org.example.models.User;
import org.example.models.UserRole;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserDaoTest {

    private final UserDao userDao = new UserDao();

    @Test
    void testRegisterUser() {

        String unique = String.valueOf(System.currentTimeMillis());

        User user = new User();
        user.setEmail("test_" + unique + "@gmail.com");
        user.setUsername("testuser_" + unique);
        user.setPassword("$2a$10$hashedpassword"); // dummy bcrypt hash
        user.setRole(UserRole.PERSONAL);

        boolean result = userDao.register(user);
        assertTrue(result);
    }

    @Test
    void testFindByUsernameOrEmail() {

        String unique = String.valueOf(System.currentTimeMillis());

        User user = new User();
        user.setEmail("find_" + unique + "@gmail.com");
        user.setUsername("finduser_" + unique);
        user.setPassword("$2a$10$hashedpassword");
        user.setRole(UserRole.PERSONAL);

        userDao.register(user);

        User found = userDao.findByUsernameOrEmail(user.getUsername());
        assertNotNull(found);
        assertEquals(user.getUsername(), found.getUsername());
    }
}
