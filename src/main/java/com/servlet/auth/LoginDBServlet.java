package com.servlet.auth;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controller Servlet for user login validation.
 *
 * This servlet handles login requests:
 * 1. Receives form data from login.html
 * 2. Extracts username and password parameters
 * 3. Calls ValidateLogin model to check credentials
 * 4. Returns "Login Success" or "Invalid password" message
 *
 * URL Pattern: /LoginDBServlet
 *
 * @author Course: Java Servlets Tutorial
 */
@WebServlet("/LoginDBServlet")
public class LoginDBServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * Handles POST requests from the login form.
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

        // Create instance of the Model class
        ValidateLogin validate = new ValidateLogin();

        // Call the checkLogin method to validate credentials
        boolean isValid = validate.checkLogin(userName, password);

        // Send appropriate response based on result
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Login Result</title></head>");
        out.println("<body>");

        if (isValid) {
            // Login successful
            out.println("<h2 style='color: green;'>Login Success!</h2>");
            out.println("<p>Welcome, " + userName + "!</p>");
            out.println("<p>You have been authenticated successfully.</p>");
        } else {
            // Login failed - invalid credentials
            out.println("<h2 style='color: red;'>Invalid password!</h2>");
            out.println("<p>The username or password you entered is incorrect.</p>");
            out.println("<p><a href='login.html'>Try again</a></p>");
            out.println("<p>Don't have an account? <a href='register.html'>Register here</a></p>");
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
