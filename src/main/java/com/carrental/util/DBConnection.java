package com.carrental.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Logger;

public class DBConnection {
    private static final Logger logger = Logger.getLogger(DBConnection.class.getName());

    // ✅ Change these values based on your MySQL setup
    private static final String URL = "jdbc:mysql://localhost:3306/car_rental_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Keerthana_sp02";

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            logger.info("✅ Connected to MySQL database successfully!");
        } catch (ClassNotFoundException e) {
            logger.severe("❌ MySQL JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            logger.severe("❌ Database connection failed: " + e.getMessage());
        }
        return connection;
    }
}