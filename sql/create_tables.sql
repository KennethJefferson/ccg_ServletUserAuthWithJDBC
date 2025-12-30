-- =====================================================
-- Database Setup Script for Servlet User Authentication
-- Database: Oracle
-- =====================================================

-- Connect to Oracle SQL*Plus:
-- sqlplus username/password

-- Create the users table
-- The user_name column has a PRIMARY KEY constraint
-- which means:
-- 1. It must be unique (no duplicate usernames allowed)
-- 2. It cannot be NULL
-- 3. If you try to insert a duplicate username, you will get:
--    "ORA-00001: unique constraint violated"

CREATE TABLE users (
    user_name VARCHAR2(20) PRIMARY KEY,
    password VARCHAR2(20),
    country VARCHAR2(13)
);

-- Verify table creation
-- SELECT * FROM users;

-- =====================================================
-- Sample Data (Optional)
-- =====================================================

-- Insert sample users for testing
-- INSERT INTO users VALUES ('john', 'abc', 'India');
-- INSERT INTO users VALUES ('jane', 'xyz', 'USA');
-- INSERT INTO users VALUES ('bob', '123', 'UK');

-- Verify data
-- SELECT * FROM users;

-- =====================================================
-- Useful Queries
-- =====================================================

-- View all users
-- SELECT * FROM users;

-- View specific user
-- SELECT * FROM users WHERE user_name = 'john';

-- Delete a user
-- DELETE FROM users WHERE user_name = 'john';

-- Drop table (if needed to recreate)
-- DROP TABLE users;

-- =====================================================
-- Notes
-- =====================================================

-- 1. The PRIMARY KEY constraint on user_name ensures uniqueness
-- 2. VARCHAR2 is Oracle-specific; for MySQL use VARCHAR
-- 3. In production, passwords should be hashed, not stored as plain text
-- 4. Consider adding additional columns:
--    - email VARCHAR2(50) UNIQUE
--    - created_date DATE DEFAULT SYSDATE
--    - last_login DATE
