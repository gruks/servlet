package com.studentportal.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Simple database connection utility without .env dependency
 * Update the credentials directly in this file
 */
public class DBConnectionSimple {
    
    // Database credentials - UPDATE THESE VALUES
    private static final String URL = "jdbc:mysql://localhost:3306/student_portal_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "@estheticSQL1";
    
    /**
     * Establishes and returns a database connection
     * @return Connection object
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            System.out.println("Connecting to database...");
            System.out.println("URL: " + URL);
            System.out.println("Username: " + USERNAME);
            
            Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("✓ Database connection successful!");
            return connection;
            
        } catch (ClassNotFoundException e) {
            System.err.println("✗ MySQL JDBC Driver not found");
            throw new SQLException("MySQL JDBC Driver not found", e);
        } catch (SQLException e) {
            System.err.println("✗ Database connection failed:");
            System.err.println("URL: " + URL);
            System.err.println("Username: " + USERNAME);
            System.err.println("Error: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Closes the database connection
     * @param connection Connection to close
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}