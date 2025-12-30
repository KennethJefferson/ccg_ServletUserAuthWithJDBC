package com.servlet.auth;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Model class for user login validation.
 *
 * This class handles the business logic of validating user credentials
 * against the database. It follows the MVC pattern where this is the Model.
 *
 * @author Course: Java Servlets Tutorial
 */
public class ValidateLogin {

    /**
     * Checks if the provided login credentials are valid.
     *
     * Uses PreparedStatement for secure parameterized queries.
     * Queries the database for a user with matching username AND password.
     *
     * Since username has a PRIMARY KEY constraint, there can only be
     * one user with a given username, so we'll get at most one record.
     *
     * @param userName The username to validate
     * @param password The password to validate
     * @return true if credentials are valid, false otherwise
     */
    public boolean checkLogin(String userName, String password) {
        boolean isValid = false;

        // Get database connection from our utility class
        Connection con = DBConnection.getConnection();

        try {
            // PreparedStatement with parameterized query
            // Select username where both username and password match
            PreparedStatement psmt = con.prepareStatement(
                    "SELECT user_name FROM users WHERE user_name = ? AND password = ?"
            );

            // Set the values for each placeholder
            psmt.setString(1, userName);  // First ? = username
            psmt.setString(2, password);  // Second ? = password

            // For SELECT queries, use executeQuery() which returns a ResultSet
            ResultSet rs = psmt.executeQuery();

            // If we found a matching record, the credentials are valid
            // rs.next() returns true if there's a row, false if empty
            if (rs.next()) {
                isValid = true;
            }

            // Close resources
            rs.close();
            psmt.close();

        } catch (SQLException e) {
            System.out.println("Error during login validation: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Always close the connection
            DBConnection.closeConnection(con);
        }

        return isValid;
    }
}
