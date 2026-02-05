package org.example.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    // Hash password with salt (BCrypt handles salt internally)
    public static String hashPassword(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(12));
    }

    // Verify password
    public static boolean verifyPassword(String plainPassword, String hashedPassword) {
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}
