package org.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.InputStream;

public class DBConnection {

    private static Connection connection;

    // Private constructor to prevent object creation
    private DBConnection() {}

    public static Connection getConnection() {

        try {
            if (connection == null || connection.isClosed()) {

                // Load database properties
                Properties properties = new Properties();
                InputStream inputStream = DBConnection.class
                        .getClassLoader()
                        .getResourceAsStream("db.properties");

                if (inputStream == null) {
                    throw new RuntimeException("db.properties file not found");
                }

                properties.load(inputStream);

                String url = properties.getProperty("db.url");
                String username = properties.getProperty("db.username");
                String password = properties.getProperty("db.password");

                // Load JDBC Driver
                Class.forName("com.mysql.cj.jdbc.Driver");

                // Create connection
                connection = DriverManager.getConnection(url, username, password);
            }

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("Database connection failed.");
            e.printStackTrace();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return connection;
    }
}
