package com.servlet.auth;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database Connection utility class.
 *
 * Provides a centralized method for establishing database connections.
 * In real-time applications, we create a connection method and whoever
 * wants to utilize that connection just calls the getConnection method.
 *
 * @author Course: Java Servlets Tutorial
 */
public class DBConnection {

    // Database configuration - Update these values for your environment
    private static final String DB_URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String DB_USER = "your_username";
    private static final String DB_PASSWORD = "your_password";
    private static final String JDBC_DRIVER = "oracle.jdbc.driver.OracleDriver";

    private static Connection connection;

    /**
     * Establishes and returns a database connection.
     *
     * This method is called by other classes (RegisterUser, ValidateLogin)
     * to get a connection object. The calling class then performs whatever
     * database operations it needs using this connection.
     *
     * @return Connection object to the Oracle database
     */
    public static Connection getConnection() {
        try {
            // Load the Oracle JDBC driver
            Class.forName(JDBC_DRIVER);

            // Establish the connection
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

        } catch (ClassNotFoundException e) {
            System.out.println("Oracle JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }

        return connection;
    }

    /**
     * Closes the database connection.
     *
     * @param conn Connection to close
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
