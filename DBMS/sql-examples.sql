-- =============================================================
-- SQL EXAMPLES - Practice Queries
-- Run these in MySQL, PostgreSQL, or any SQL database
-- =============================================================

-- =============================================================
-- SECTION 1: DATABASE OPERATIONS
-- =============================================================

-- Create a new database
CREATE DATABASE IF NOT EXISTS school_db;

-- Use the database
USE school_db;

-- Show all databases
SHOW DATABASES;


-- =============================================================
-- SECTION 2: CREATE TABLES
-- =============================================================

-- Create Students table
CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE,
    age INT CHECK (age >= 16 AND age <= 30),
    city VARCHAR(50) DEFAULT 'Unknown',
    marks DECIMAL(5,2),
    enrollment_date DATE,
    is_active BOOLEAN DEFAULT TRUE
);

-- Create Departments table
CREATE TABLE departments (
    dept_id INT PRIMARY KEY AUTO_INCREMENT,
    dept_name VARCHAR(50) NOT NULL UNIQUE,
    building VARCHAR(30)
);

-- Create Courses table with Foreign Key
CREATE TABLE courses (
    course_id INT PRIMARY KEY AUTO_INCREMENT,
    course_name VARCHAR(100) NOT NULL,
    credits INT DEFAULT 3,
    dept_id INT,
    FOREIGN KEY (dept_id) REFERENCES departments(dept_id)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);

-- Create Enrollments table (Many-to-Many relationship)
CREATE TABLE enrollments (
    enrollment_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT,
    course_id INT,
    grade CHAR(2),
    enrolled_date DATE DEFAULT (CURRENT_DATE),
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE
);

-- Create Employees table (for Self Join example)
CREATE TABLE employees (
    emp_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    salary DECIMAL(10,2),
    hire_date DATE,
    manager_id INT,
    FOREIGN KEY (manager_id) REFERENCES employees(emp_id)
);


-- =============================================================
-- SECTION 3: INSERT DATA
-- =============================================================

-- Insert into departments
INSERT INTO departments (dept_name, building) VALUES
    ('Computer Science', 'Block A'),
    ('Mathematics', 'Block B'),
    ('Physics', 'Block C'),
    ('Chemistry', 'Block C');

-- Insert into students
INSERT INTO students (name, email, age, city, marks, enrollment_date) VALUES
    ('Rahul Kumar', 'rahul@email.com', 20, 'Delhi', 85.50, '2023-08-15'),
    ('Priya Sharma', 'priya@email.com', 21, 'Mumbai', 92.00, '2023-08-15'),
    ('Amit Singh', 'amit@email.com', 19, 'Delhi', 78.50, '2023-08-20'),
    ('Sara Khan', 'sara@email.com', 22, 'Pune', 88.00, '2023-08-18'),
    ('Vikram Patel', 'vikram@email.com', 20, 'Mumbai', 76.50, '2023-08-22'),
    ('Neha Gupta', 'neha@email.com', 21, 'Bangalore', 95.00, '2023-08-15'),
    ('Arjun Reddy', 'arjun@email.com', 23, 'Chennai', 82.50, '2023-08-25'),
    ('Anjali Verma', NULL, 20, 'Delhi', 71.00, '2023-08-28'),
    ('Rohit Joshi', 'rohit@email.com', 22, 'Pune', 89.50, '2023-08-30'),
    ('Kavya Nair', 'kavya@email.com', 19, 'Bangalore', 93.00, '2023-09-01');

-- Insert into courses
INSERT INTO courses (course_name, credits, dept_id) VALUES
    ('Data Structures', 4, 1),
    ('Algorithms', 4, 1),
    ('Calculus', 3, 2),
    ('Linear Algebra', 3, 2),
    ('Quantum Mechanics', 4, 3),
    ('Organic Chemistry', 4, 4),
    ('Database Systems', 3, 1),
    ('Machine Learning', 4, 1);

-- Insert into enrollments
INSERT INTO enrollments (student_id, course_id, grade) VALUES
    (1, 1, 'A'),
    (1, 2, 'B+'),
    (2, 1, 'A+'),
    (2, 7, 'A'),
    (3, 3, 'B'),
    (4, 1, 'A-'),
    (5, 5, 'B+'),
    (6, 1, 'A+'),
    (6, 2, 'A'),
    (7, 6, 'B'),
    (8, 3, 'C+'),
    (9, 7, 'A'),
    (10, 8, 'A+');

-- Insert into employees (for Self Join)
INSERT INTO employees (name, salary, hire_date, manager_id) VALUES
    ('John CEO', 150000, '2015-01-10', NULL),
    ('Sarah VP', 120000, '2016-03-15', 1),
    ('Mike Manager', 90000, '2017-06-20', 2),
    ('Lisa Developer', 70000, '2019-09-01', 3),
    ('Tom Developer', 68000, '2020-01-15', 3),
    ('Anna Intern', 35000, '2023-06-01', 3);


-- =============================================================
-- SECTION 4: SELECT QUERIES
-- =============================================================

-- Select all columns
SELECT * FROM students;

-- Select specific columns
SELECT name, marks, city FROM students;

-- Select with alias
SELECT
    name AS "Student Name",
    marks AS "Score",
    city AS "Location"
FROM students;

-- Select with calculation
SELECT
    name,
    marks,
    marks * 1.1 AS "Marks with 10% Bonus"
FROM students;


-- =============================================================
-- SECTION 5: WHERE CLAUSE & OPERATORS
-- =============================================================

-- Simple condition
SELECT * FROM students WHERE city = 'Delhi';

-- Greater than
SELECT * FROM students WHERE marks > 85;

-- Between operator
SELECT * FROM students WHERE marks BETWEEN 75 AND 90;

-- IN operator
SELECT * FROM students WHERE city IN ('Delhi', 'Mumbai', 'Pune');

-- NOT IN
SELECT * FROM students WHERE city NOT IN ('Delhi', 'Mumbai');

-- IS NULL
SELECT * FROM students WHERE email IS NULL;

-- IS NOT NULL
SELECT * FROM students WHERE email IS NOT NULL;

-- AND operator
SELECT * FROM students
WHERE city = 'Delhi' AND marks > 80;

-- OR operator
SELECT * FROM students
WHERE city = 'Delhi' OR city = 'Mumbai';

-- NOT operator
SELECT * FROM students
WHERE NOT city = 'Delhi';

-- Combined conditions
SELECT * FROM students
WHERE (city = 'Delhi' OR city = 'Mumbai')
AND marks > 80;


-- =============================================================
-- SECTION 6: LIKE OPERATOR (Pattern Matching)
-- =============================================================

-- Names starting with 'A'
SELECT * FROM students WHERE name LIKE 'A%';

-- Names ending with 'a'
SELECT * FROM students WHERE name LIKE '%a';

-- Names containing 'Kumar'
SELECT * FROM students WHERE name LIKE '%Kumar%';

-- Names with 'a' in second position
SELECT * FROM students WHERE name LIKE '_a%';

-- Email from specific domain
SELECT * FROM students WHERE email LIKE '%@email.com';


-- =============================================================
-- SECTION 7: ORDER BY, LIMIT, DISTINCT
-- =============================================================

-- Order by marks ascending
SELECT * FROM students ORDER BY marks ASC;

-- Order by marks descending
SELECT * FROM students ORDER BY marks DESC;

-- Order by multiple columns
SELECT * FROM students
ORDER BY city ASC, marks DESC;

-- Limit results
SELECT * FROM students LIMIT 5;

-- Top 3 students by marks
SELECT * FROM students
ORDER BY marks DESC
LIMIT 3;

-- Pagination (skip first 3, get next 3)
SELECT * FROM students
ORDER BY student_id
LIMIT 3 OFFSET 3;

-- Distinct cities
SELECT DISTINCT city FROM students;

-- Count distinct cities
SELECT COUNT(DISTINCT city) AS unique_cities FROM students;


-- =============================================================
-- SECTION 8: AGGREGATE FUNCTIONS
-- =============================================================

-- Count total students
SELECT COUNT(*) AS total_students FROM students;

-- Sum of all marks
SELECT SUM(marks) AS total_marks FROM students;

-- Average marks
SELECT AVG(marks) AS average_marks FROM students;

-- Maximum marks
SELECT MAX(marks) AS highest_marks FROM students;

-- Minimum marks
SELECT MIN(marks) AS lowest_marks FROM students;

-- Multiple aggregates
SELECT
    COUNT(*) AS total_students,
    AVG(marks) AS avg_marks,
    MAX(marks) AS max_marks,
    MIN(marks) AS min_marks,
    SUM(marks) AS sum_marks
FROM students;

-- Aggregate with condition
SELECT
    AVG(marks) AS avg_delhi_marks
FROM students
WHERE city = 'Delhi';


-- =============================================================
-- SECTION 9: GROUP BY & HAVING
-- =============================================================

-- Count students per city
SELECT
    city,
    COUNT(*) AS student_count
FROM students
GROUP BY city;

-- Average marks per city
SELECT
    city,
    AVG(marks) AS avg_marks
FROM students
GROUP BY city;

-- Max marks per city, ordered
SELECT
    city,
    MAX(marks) AS highest_marks
FROM students
GROUP BY city
ORDER BY highest_marks DESC;

-- HAVING - filter groups
SELECT
    city,
    COUNT(*) AS student_count,
    AVG(marks) AS avg_marks
FROM students
GROUP BY city
HAVING COUNT(*) > 1;

-- Cities with average marks > 80
SELECT
    city,
    AVG(marks) AS avg_marks
FROM students
GROUP BY city
HAVING AVG(marks) > 80;

-- Complete query with WHERE, GROUP BY, HAVING, ORDER BY
SELECT
    city,
    COUNT(*) AS count,
    AVG(marks) AS avg_marks
FROM students
WHERE age >= 20
GROUP BY city
HAVING COUNT(*) >= 2
ORDER BY avg_marks DESC;


-- =============================================================
-- SECTION 10: UPDATE DATA
-- =============================================================

-- Update single column
UPDATE students
SET marks = 90
WHERE student_id = 1;

-- Update multiple columns
UPDATE students
SET marks = 88, city = 'Bangalore'
WHERE name = 'Rahul Kumar';

-- Update with calculation
UPDATE students
SET marks = marks + 5
WHERE city = 'Delhi';

-- Update all students in Mumbai to active
UPDATE students
SET is_active = TRUE
WHERE city = 'Mumbai';

-- Verify updates
SELECT * FROM students WHERE student_id IN (1, 3, 8);


-- =============================================================
-- SECTION 11: DELETE DATA
-- =============================================================

-- Delete specific row (use with caution!)
-- DELETE FROM students WHERE student_id = 10;

-- Delete rows matching condition
-- DELETE FROM students WHERE marks < 50;

-- Delete all rows (table remains)
-- DELETE FROM students;

-- TRUNCATE - faster delete all, resets auto-increment
-- TRUNCATE TABLE students;

-- Note: Uncomment above to actually delete


-- =============================================================
-- SECTION 12: ALTER TABLE
-- =============================================================

-- Add new column
ALTER TABLE students
ADD COLUMN phone VARCHAR(15);

-- Add column with default
ALTER TABLE students
ADD COLUMN status VARCHAR(20) DEFAULT 'active';

-- Modify column datatype
ALTER TABLE students
MODIFY COLUMN phone VARCHAR(20);

-- Rename column
ALTER TABLE students
CHANGE COLUMN phone contact_number VARCHAR(20);

-- Drop column
ALTER TABLE students
DROP COLUMN status;

-- Check table structure
DESCRIBE students;


-- =============================================================
-- SECTION 13: INNER JOIN
-- =============================================================

-- Students and their enrolled courses
SELECT
    s.name AS student_name,
    c.course_name,
    e.grade
FROM students s
INNER JOIN enrollments e ON s.student_id = e.student_id
INNER JOIN courses c ON e.course_id = c.course_id;

-- Courses with department names
SELECT
    c.course_name,
    c.credits,
    d.dept_name
FROM courses c
INNER JOIN departments d ON c.dept_id = d.dept_id;

-- Students enrolled in Computer Science courses
SELECT
    s.name,
    c.course_name,
    d.dept_name
FROM students s
INNER JOIN enrollments e ON s.student_id = e.student_id
INNER JOIN courses c ON e.course_id = c.course_id
INNER JOIN departments d ON c.dept_id = d.dept_id
WHERE d.dept_name = 'Computer Science';


-- =============================================================
-- SECTION 14: LEFT JOIN
-- =============================================================

-- All students with their courses (NULL if not enrolled)
SELECT
    s.name AS student_name,
    c.course_name
FROM students s
LEFT JOIN enrollments e ON s.student_id = e.student_id
LEFT JOIN courses c ON e.course_id = c.course_id;

-- Students who haven't enrolled in any course
SELECT
    s.name AS student_name
FROM students s
LEFT JOIN enrollments e ON s.student_id = e.student_id
WHERE e.enrollment_id IS NULL;


-- =============================================================
-- SECTION 15: RIGHT JOIN
-- =============================================================

-- All courses with enrolled students (NULL if no enrollment)
SELECT
    c.course_name,
    s.name AS student_name
FROM students s
RIGHT JOIN enrollments e ON s.student_id = e.student_id
RIGHT JOIN courses c ON e.course_id = c.course_id;

-- Courses with no enrollments
SELECT
    c.course_name
FROM enrollments e
RIGHT JOIN courses c ON e.course_id = c.course_id
WHERE e.enrollment_id IS NULL;


-- =============================================================
-- SECTION 16: FULL OUTER JOIN (MySQL workaround)
-- =============================================================

-- All students and all courses (MySQL uses UNION)
SELECT
    s.name AS student_name,
    c.course_name
FROM students s
LEFT JOIN enrollments e ON s.student_id = e.student_id
LEFT JOIN courses c ON e.course_id = c.course_id

UNION

SELECT
    s.name AS student_name,
    c.course_name
FROM students s
RIGHT JOIN enrollments e ON s.student_id = e.student_id
RIGHT JOIN courses c ON e.course_id = c.course_id;


-- =============================================================
-- SECTION 17: SELF JOIN
-- =============================================================

-- Employees with their managers
SELECT
    e.name AS employee,
    m.name AS manager
FROM employees e
LEFT JOIN employees m ON e.manager_id = m.emp_id;

-- Only employees who have a manager
SELECT
    e.name AS employee,
    m.name AS manager
FROM employees e
INNER JOIN employees m ON e.manager_id = m.emp_id;


-- =============================================================
-- SECTION 18: CROSS JOIN
-- =============================================================

-- All possible student-course combinations
SELECT
    s.name AS student,
    c.course_name AS course
FROM students s
CROSS JOIN courses c
LIMIT 20; -- Limiting because cross join can be huge!


-- =============================================================
-- SECTION 19: SET OPERATIONS
-- =============================================================

-- Create sample tables for set operations
CREATE TABLE cs_students (
    name VARCHAR(50)
);

CREATE TABLE math_students (
    name VARCHAR(50)
);

INSERT INTO cs_students VALUES ('Alice'), ('Bob'), ('Charlie'), ('Diana');
INSERT INTO math_students VALUES ('Charlie'), ('Diana'), ('Eve'), ('Frank');

-- UNION (removes duplicates)
SELECT name FROM cs_students
UNION
SELECT name FROM math_students;

-- UNION ALL (keeps duplicates)
SELECT name FROM cs_students
UNION ALL
SELECT name FROM math_students;

-- INTERSECT (common in both) - MySQL workaround
SELECT name FROM cs_students
WHERE name IN (SELECT name FROM math_students);

-- EXCEPT (in first but not in second) - MySQL workaround
SELECT name FROM cs_students
WHERE name NOT IN (SELECT name FROM math_students);

-- Cleanup
DROP TABLE cs_students;
DROP TABLE math_students;


-- =============================================================
-- SECTION 20: SUBQUERIES
-- =============================================================

-- Students with marks above average
SELECT name, marks
FROM students
WHERE marks > (
    SELECT AVG(marks) FROM students
);

-- Students enrolled in courses
SELECT name
FROM students
WHERE student_id IN (
    SELECT DISTINCT student_id FROM enrollments
);

-- Students NOT enrolled in any course
SELECT name
FROM students
WHERE student_id NOT IN (
    SELECT DISTINCT student_id FROM enrollments
);

-- Highest marks per city using subquery
SELECT s1.name, s1.city, s1.marks
FROM students s1
WHERE s1.marks = (
    SELECT MAX(s2.marks)
    FROM students s2
    WHERE s2.city = s1.city
);

-- Subquery in FROM clause
SELECT city, avg_marks
FROM (
    SELECT city, AVG(marks) AS avg_marks
    FROM students
    GROUP BY city
) AS city_avg
WHERE avg_marks > 80;


-- =============================================================
-- SECTION 21: VIEWS
-- =============================================================

-- Create a view for top students
CREATE VIEW top_students AS
SELECT
    name,
    marks,
    city
FROM students
WHERE marks > 85
ORDER BY marks DESC;

-- Query the view
SELECT * FROM top_students;

-- Create a view with joins
CREATE VIEW student_courses AS
SELECT
    s.name AS student_name,
    c.course_name,
    d.dept_name,
    e.grade
FROM students s
JOIN enrollments e ON s.student_id = e.student_id
JOIN courses c ON e.course_id = c.course_id
JOIN departments d ON c.dept_id = d.dept_id;

-- Query the joined view
SELECT * FROM student_courses;

-- Update a view
CREATE OR REPLACE VIEW top_students AS
SELECT
    name,
    marks,
    city,
    email
FROM students
WHERE marks > 90
ORDER BY marks DESC;

-- Drop a view
-- DROP VIEW top_students;
-- DROP VIEW student_courses;


-- =============================================================
-- SECTION 22: TRANSACTIONS
-- =============================================================

-- Create accounts table for transaction demo
CREATE TABLE accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(50),
    balance DECIMAL(10,2)
);

INSERT INTO accounts VALUES
    (1, 'Alice', 10000.00),
    (2, 'Bob', 5000.00);

-- Transaction: Transfer money from Alice to Bob
START TRANSACTION;

UPDATE accounts
SET balance = balance - 1000
WHERE account_id = 1;

UPDATE accounts
SET balance = balance + 1000
WHERE account_id = 2;

-- If everything is OK
COMMIT;

-- Check balances
SELECT * FROM accounts;

-- Transaction with ROLLBACK example
START TRANSACTION;

UPDATE accounts
SET balance = balance - 2000
WHERE account_id = 1;

-- Oops, wrong amount! Undo
ROLLBACK;

-- Check - should be unchanged
SELECT * FROM accounts;

-- Transaction with SAVEPOINT
START TRANSACTION;

SAVEPOINT before_transfer;

UPDATE accounts SET balance = balance - 500 WHERE account_id = 1;
UPDATE accounts SET balance = balance + 500 WHERE account_id = 2;

-- Something went wrong with second update, rollback to savepoint
ROLLBACK TO before_transfer;

-- Or commit if all is well
COMMIT;


-- =============================================================
-- SECTION 23: USEFUL QUERIES
-- =============================================================

-- Count enrollments per course
SELECT
    c.course_name,
    COUNT(e.student_id) AS enrollment_count
FROM courses c
LEFT JOIN enrollments e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
ORDER BY enrollment_count DESC;

-- Students with their total enrolled credits
SELECT
    s.name,
    SUM(c.credits) AS total_credits
FROM students s
JOIN enrollments e ON s.student_id = e.student_id
JOIN courses c ON e.course_id = c.course_id
GROUP BY s.student_id, s.name
ORDER BY total_credits DESC;

-- Most popular course
SELECT
    c.course_name,
    COUNT(*) AS enrollments
FROM courses c
JOIN enrollments e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
ORDER BY enrollments DESC
LIMIT 1;

-- Students ranking by marks
SELECT
    name,
    marks,
    RANK() OVER (ORDER BY marks DESC) AS rank_by_marks
FROM students;

-- Running total of marks (window function)
SELECT
    name,
    city,
    marks,
    SUM(marks) OVER (PARTITION BY city ORDER BY marks) AS running_total
FROM students;


-- =============================================================
-- CLEANUP (Uncomment to drop all tables)
-- =============================================================

-- DROP VIEW IF EXISTS top_students;
-- DROP VIEW IF EXISTS student_courses;
-- DROP TABLE IF EXISTS enrollments;
-- DROP TABLE IF EXISTS courses;
-- DROP TABLE IF EXISTS departments;
-- DROP TABLE IF EXISTS students;
-- DROP TABLE IF EXISTS employees;
-- DROP TABLE IF EXISTS accounts;
-- DROP DATABASE IF EXISTS school_db;


-- =============================================================
-- END OF SQL EXAMPLES
-- =============================================================
