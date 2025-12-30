# Changelog

All notable changes to this project will be documented in this file.

## [1.0.0] - 2024-12-29

### Added
- Initial release of Servlet User Authentication with JDBC
- User registration functionality with username, password, and country
- User login functionality with credential validation
- Oracle database integration using JDBC
- PreparedStatement for secure parameterized queries
- MVC architecture pattern implementation
- HTML forms for registration and login
- Database connection utility class (DBConnection.java)
- SQL script for table creation
- Comprehensive documentation (README.md, USAGE.md)

### Components
- **DBConnection.java**: Centralized database connection management
- **RegisterUser.java**: Model class for user registration (INSERT operations)
- **ValidateLogin.java**: Model class for login validation (SELECT operations)
- **RegisterUserServlet.java**: Controller for handling registration requests
- **LoginDBServlet.java**: Controller for handling login requests
- **register.html**: User registration form
- **login.html**: User login form
- **web.xml**: Web application deployment descriptor
- **create_tables.sql**: Database schema creation script

### Key Features
- Primary key constraint on username (enforces uniqueness)
- Error handling for duplicate registration attempts
- Clean separation of concerns (MVC pattern)
- Responsive HTML forms with CSS styling

### Source
Generated from Java Servlets Tutorial - Lectures 61-63:
- Lecture 61: Servlets Register Login User Example Part 1
- Lecture 62: Servlets Register Login User Example Part 2
- Lecture 63: Servlets Register Login User Example Part 3

---

## Future Enhancements (Planned)

### [1.1.0] - Planned
- [ ] Password hashing with SHA-256
- [ ] Session management after successful login
- [ ] Logout functionality
- [ ] Email field with validation
- [ ] Remember me checkbox

### [1.2.0] - Planned
- [ ] MySQL database support
- [ ] Connection pooling
- [ ] Password recovery feature
- [ ] Account lockout after failed attempts

### [2.0.0] - Planned
- [ ] JSP-based views (replacing direct servlet output)
- [ ] Bootstrap CSS framework integration
- [ ] AJAX-based form submission
- [ ] RESTful API endpoints
