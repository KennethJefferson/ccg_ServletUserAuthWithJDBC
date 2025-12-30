package com.servlet.auth;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controller Servlet for user registration.
 *
 * This servlet handles registration requests:
 * 1. Receives form data from register.html
 * 2. Extracts username, password, and country parameters
 * 3. Calls RegisterUser model to insert into database
 * 4. Returns success or error message to the client
 *
 * URL Pattern: /RegisterUserServlet
 *
 * @author Course: Java Servlets Tutorial
 */
@WebServlet("/RegisterUserServlet")
public class RegisterUserServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * Handles POST requests from the registration form.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set response content type
        response.setContentType("text/html");

        // Get the PrintWriter to send response to client
        PrintWriter out = response.getWriter();

        // Extract values from the form
        String userName = request.getParameter("userName");
        String password = request.getParameter("password");
        String country = request.getParameter("country");

        // Create instance of the Model class
        RegisterUser register = new RegisterUser();

        // Call the registerUser method to insert into database
        boolean isRegistered = register.registerUser(userName, password, country);

        // Send appropriate response based on result
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Registration Result</title></head>");
        out.println("<body>");

        if (isRegistered) {
            // Registration successful
            out.println("<h2 style='color: green;'>You have been registered successfully!</h2>");
            out.println("<p>Username: " + userName + "</p>");
            out.println("<p>Country: " + country + "</p>");
            out.println("<p><a href='login.html'>Click here to login</a></p>");
        } else {
            // Registration failed (possibly duplicate username)
            out.println("<h2 style='color: red;'>Error while registering!</h2>");
            out.println("<p>The username may already exist (unique constraint violated).</p>");
            out.println("<p><a href='register.html'>Try again with a different username</a></p>");
        }

        out.println("</body>");
        out.println("</html>");

        out.close();
    }

    /**
     * Handles GET requests - redirects to POST.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
