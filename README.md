# Project: Servlet User Authentication with JDBC

A complete user registration and login application using Java Servlets and JDBC with Oracle Database.

## Overview

This project demonstrates a full authentication flow using the MVC (Model-View-Controller) pattern:
- **Model**: `RegisterUser.java`, `ValidateLogin.java` - Business logic and database operations
- **View**: `register.html`, `login.html` - User interface
- **Controller**: `RegisterUserServlet.java`, `LoginDBServlet.java` - Request handling

## Features

- User Registration with username, password, and country
- User Login with credential validation
- Oracle Database integration via JDBC
- Prepared Statements for secure database operations
- Primary key constraint on username (unique usernames)
- MVC architecture pattern

## Tech Stack

- Java Servlets (javax.servlet)
- JDBC (Java Database Connectivity)
- Oracle Database
- HTML5

## Project Structure

```
Project_ServletUserAuthWithJDBC/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── servlet/
│       │           └── auth/
│       │               ├── DBConnection.java
│       │               ├── RegisterUser.java
│       │               ├── ValidateLogin.java
│       │               ├── RegisterUserServlet.java
│       │               └── LoginDBServlet.java
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml
│           ├── register.html
│           └── login.html
├── sql/
│   └── create_tables.sql
├── README.md
├── USAGE.md
└── CHANGELOG.md
```

## Prerequisites

1. **JDK 8 or higher**
2. **Apache Tomcat 9.x** (or compatible servlet container)
3. **Oracle Database** (11g or higher)
4. **Oracle JDBC Driver** (ojdbc8.jar)

## Database Setup

1. Connect to Oracle SQL*Plus:
   ```sql
   sqlplus username/password
   ```

2. Create the users table:
   ```sql
   CREATE TABLE users (
       user_name VARCHAR2(20) PRIMARY KEY,
       password VARCHAR2(20),
       country VARCHAR2(13)
   );
   ```

## Configuration

1. Update database credentials in `DBConnection.java`:
   ```java
   private static final String DB_URL = "jdbc:oracle:thin:@localhost:1521:xe";
   private static final String DB_USER = "your_username";
   private static final String DB_PASSWORD = "your_password";
   ```

2. Add Oracle JDBC driver to your project's classpath or `WEB-INF/lib` folder.

## Deployment

1. Compile the Java source files
2. Create a WAR file or deploy directly to Tomcat's webapps folder
3. Start Tomcat server
4. Access the application:
   - Registration: `http://localhost:8080/Project_ServletUserAuthWithJDBC/register.html`
   - Login: `http://localhost:8080/Project_ServletUserAuthWithJDBC/login.html`

## How It Works

### Registration Flow
1. User fills out registration form (username, password, country)
2. Form submits to `RegisterUserServlet`
3. Servlet extracts parameters and calls `RegisterUser.registerUser()`
4. Model class uses PreparedStatement to INSERT into database
5. Returns success/failure message to user

### Login Flow
1. User enters credentials on login form
2. Form submits to `LoginDBServlet`
3. Servlet extracts parameters and calls `ValidateLogin.checkLogin()`
4. Model class queries database with PreparedStatement
5. Returns login success or "Invalid password" message

## Key Concepts Demonstrated

1. **PreparedStatement**: Secure way to execute SQL with parameterized queries
2. **MVC Pattern**: Separation of concerns between Model, View, and Controller
3. **Database Connection Management**: Centralized connection handling
4. **Primary Key Constraints**: Ensuring unique usernames

## Source Course

Generated from: Java Servlets Tutorial - Lectures 61-63 (Register Login User Example Parts 1-3)
