package com.servlet.auth;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Model class for user registration.
 *
 * This class handles the business logic of inserting new user records
 * into the database. It follows the MVC pattern where this is the Model.
 *
 * @author Course: Java Servlets Tutorial
 */
public class RegisterUser {

    /**
     * Registers a new user in the database.
     *
     * Uses PreparedStatement for secure parameterized queries.
     * PreparedStatement is simpler than Statement for setting values -
     * you just give question marks in the query and then set values by index.
     *
     * @param userName The username (must be unique - primary key)
     * @param password The user's password
     * @param country  The user's country
     * @return true if registration successful, false otherwise
     */
    public boolean registerUser(String userName, String password, String country) {
        // Default to false - will set to true if insert succeeds
        boolean isRegistered = false;

        // Get database connection from our utility class
        Connection con = DBConnection.getConnection();

        try {
            // PreparedStatement with parameterized query
            // Using ? placeholders instead of concatenating values directly
            // This is more secure and cleaner than using Statement
            PreparedStatement psmt = con.prepareStatement(
                    "INSERT INTO users VALUES (?, ?, ?)"
            );

            // Set the values for each placeholder
            // Index starts at 1 (not 0 like arrays)
            psmt.setString(1, userName);  // First ? = username
            psmt.setString(2, password);  // Second ? = password
            psmt.setString(3, country);   // Third ? = country

            // executeUpdate() returns the number of rows affected
            // If insert succeeds, it returns 1 (one row inserted)
            // If no rows affected, returns 0
            int success = psmt.executeUpdate();

            // If rows were affected (success > 0), registration was successful
            if (success > 0) {
                isRegistered = true;
            }

            // Close the prepared statement
            psmt.close();

        } catch (SQLException e) {
            // This catches errors like:
            // - Unique constraint violated (duplicate username)
            // - Connection issues
            // - Invalid data types
            System.out.println("Error during registration: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Always close the connection
            DBConnection.closeConnection(con);
        }

        return isRegistered;
    }
}
