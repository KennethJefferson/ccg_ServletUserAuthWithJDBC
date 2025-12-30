# Usage Guide - Servlet User Authentication with JDBC

## Quick Start

### 1. Database Setup

First, set up your Oracle database:

```bash
# Connect to Oracle SQL*Plus
sqlplus your_username/your_password
```

```sql
-- Create the users table
CREATE TABLE users (
    user_name VARCHAR2(20) PRIMARY KEY,
    password VARCHAR2(20),
    country VARCHAR2(13)
);
```

### 2. Configure Database Connection

Edit `src/main/java/com/servlet/auth/DBConnection.java`:

```java
private static final String DB_URL = "jdbc:oracle:thin:@localhost:1521:xe";
private static final String DB_USER = "your_username";
private static final String DB_PASSWORD = "your_password";
```

### 3. Add Oracle JDBC Driver

Place `ojdbc8.jar` in one of:
- `WEB-INF/lib/` directory
- Tomcat's `lib/` directory
- Your project's classpath

### 4. Deploy to Tomcat

**Option A: Using IDE (Eclipse/IntelliJ)**
- Right-click project > Run As > Run on Server

**Option B: Manual WAR Deployment**
```bash
# Create WAR file
jar -cvf Project_ServletUserAuthWithJDBC.war -C build/classes . -C src/main/webapp .

# Copy to Tomcat
cp Project_ServletUserAuthWithJDBC.war $CATALINA_HOME/webapps/
```

### 5. Access the Application

- **Registration**: http://localhost:8080/Project_ServletUserAuthWithJDBC/register.html
- **Login**: http://localhost:8080/Project_ServletUserAuthWithJDBC/login.html

---

## Detailed Workflow

### Registration Process

1. Navigate to `register.html`
2. Fill in the form:
   - **Username**: Must be unique (e.g., "john")
   - **Password**: Any password (e.g., "abc")
   - **Country**: Your country (e.g., "India")
3. Click "Register Me"
4. On success: "You have been registered successfully!"
5. On failure: "Error while registering!" (likely duplicate username)

### Login Process

1. Navigate to `login.html`
2. Enter credentials:
   - **Username**: Previously registered username
   - **Password**: Corresponding password
3. Click "Login"
4. On success: "Login Success!"
5. On failure: "Invalid password!"

---

## Code Examples

### How PreparedStatement Works

```java
// Traditional Statement (vulnerable to SQL injection)
String query = "SELECT * FROM users WHERE user_name='" + userName + "'";
Statement stmt = con.createStatement();
ResultSet rs = stmt.executeQuery(query);

// PreparedStatement (safe and cleaner)
PreparedStatement psmt = con.prepareStatement(
    "SELECT * FROM users WHERE user_name = ? AND password = ?"
);
psmt.setString(1, userName);  // Index 1 = first ?
psmt.setString(2, password);  // Index 2 = second ?
ResultSet rs = psmt.executeQuery();
```

### Understanding executeUpdate()

```java
// For INSERT, UPDATE, DELETE - use executeUpdate()
// Returns number of rows affected

int rowsAffected = psmt.executeUpdate();

if (rowsAffected > 0) {
    // Success! At least one row was inserted/updated/deleted
} else {
    // No rows affected
}
```

### Understanding executeQuery()

```java
// For SELECT statements - use executeQuery()
// Returns a ResultSet

ResultSet rs = psmt.executeQuery();

if (rs.next()) {
    // Found matching record(s)
    String value = rs.getString("column_name");
} else {
    // No matching records
}
```

---

## Testing Scenarios

### Test 1: Successful Registration
```
Input:
  Username: john
  Password: abc
  Country: India

Expected Output:
  "You have been registered successfully!"

Database:
  SELECT * FROM users WHERE user_name = 'john';
  -- Returns: john | abc | India
```

### Test 2: Duplicate Username Registration
```
Input:
  Username: john (already exists)
  Password: xyz
  Country: USA

Expected Output:
  "Error while registering!"
  (Due to PRIMARY KEY constraint violation)
```

### Test 3: Successful Login
```
Input:
  Username: john
  Password: abc

Expected Output:
  "Login Success!"
```

### Test 4: Invalid Login
```
Input:
  Username: john
  Password: wrongpassword

Expected Output:
  "Invalid password!"
```

---

## Common Issues & Solutions

### Issue: "Oracle JDBC Driver not found"
**Solution**: Add ojdbc8.jar to classpath or WEB-INF/lib

### Issue: "Database connection failed"
**Solutions**:
1. Verify Oracle service is running
2. Check DB_URL, DB_USER, DB_PASSWORD values
3. Test connection with SQL*Plus first

### Issue: "unique constraint violated"
**Cause**: Trying to register with existing username
**Solution**: Use a different username

### Issue: 404 Error on Servlet
**Solutions**:
1. Verify @WebServlet annotation is present
2. Check web.xml configuration
3. Ensure servlet classes are compiled and deployed

---

## MVC Pattern Explanation

```
         ┌──────────────────────────────────────────────────┐
         │                    Client (Browser)              │
         └──────────────────────────────────────────────────┘
                          │           ▲
                    Request │       │ Response
                          ▼           │
         ┌──────────────────────────────────────────────────┐
         │              VIEW (HTML Pages)                   │
         │  - register.html                                 │
         │  - login.html                                    │
         └──────────────────────────────────────────────────┘
                          │           ▲
                   Submit │       │ Display
                          ▼           │
         ┌──────────────────────────────────────────────────┐
         │          CONTROLLER (Servlets)                   │
         │  - RegisterUserServlet.java                      │
         │  - LoginDBServlet.java                           │
         │                                                  │
         │  Responsibilities:                               │
         │  - Accept requests                               │
         │  - Extract parameters                            │
         │  - Call Model for processing                     │
         │  - Return response to View                       │
         └──────────────────────────────────────────────────┘
                          │           ▲
                    Call │       │ Result
                          ▼           │
         ┌──────────────────────────────────────────────────┐
         │            MODEL (Java Classes)                  │
         │  - RegisterUser.java                             │
         │  - ValidateLogin.java                            │
         │  - DBConnection.java                             │
         │                                                  │
         │  Responsibilities:                               │
         │  - Business logic                                │
         │  - Database operations                           │
         │  - Return results to Controller                  │
         └──────────────────────────────────────────────────┘
                          │           ▲
                   Query │       │ Data
                          ▼           │
         ┌──────────────────────────────────────────────────┐
         │              DATABASE (Oracle)                   │
         │  - users table                                   │
         └──────────────────────────────────────────────────┘
```

---

## Extending the Project

### Add Email Field

1. Modify database:
```sql
ALTER TABLE users ADD email VARCHAR2(50) UNIQUE;
```

2. Update `register.html`:
```html
<label for="email">Email:</label>
<input type="email" name="email" id="email" required>
```

3. Update `RegisterUser.java`:
```java
public boolean registerUser(String userName, String password, String country, String email) {
    PreparedStatement psmt = con.prepareStatement(
        "INSERT INTO users VALUES (?, ?, ?, ?)"
    );
    psmt.setString(4, email);
    // ...
}
```

### Add Password Hashing (Recommended for Production)

```java
import java.security.MessageDigest;

public String hashPassword(String password) {
    MessageDigest md = MessageDigest.getInstance("SHA-256");
    byte[] hash = md.digest(password.getBytes());
    // Convert to hex string
    StringBuilder hexString = new StringBuilder();
    for (byte b : hash) {
        hexString.append(String.format("%02x", b));
    }
    return hexString.toString();
}
```
