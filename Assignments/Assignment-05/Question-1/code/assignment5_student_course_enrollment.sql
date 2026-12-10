-- Assignment 5: Student, Course, and Enrollment table design
-- Database: MySQL 8
-- This script uses a dedicated database so it does not modify your project database.

CREATE DATABASE IF NOT EXISTS hcl_assignment5_db;
USE hcl_assignment5_db;

-- Drop child table first, then parent tables, so this script can be rerun.
-- These statements affect only the three tables in hcl_assignment5_db.
DROP TABLE IF EXISTS Enrollment;
DROP TABLE IF EXISTS Student;
DROP TABLE IF EXISTS Course;

-- 1. Student table
CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE
);

-- 2. Course table
CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    course_duration_months INT NOT NULL
);

-- 3. Enrollment table connects students and courses.
-- Its foreign keys must refer to existing Student and Course records.
CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    CONSTRAINT fk_enrollment_student
        FOREIGN KEY (student_id) REFERENCES Student(student_id),
    CONSTRAINT fk_enrollment_course
        FOREIGN KEY (course_id) REFERENCES Course(course_id),
    CONSTRAINT uq_student_course UNIQUE (student_id, course_id)
);

-- Insert sample students
INSERT INTO Student (student_id, student_name, email) VALUES
(101, 'Arun', 'arun@example.com'),
(102, 'Meena', 'meena@example.com'),
(103, 'Kavin', 'kavin@example.com');

-- Insert sample courses
INSERT INTO Course (course_id, course_name, course_duration_months) VALUES
(201, 'Java Full Stack', 6),
(202, 'Python Programming', 3),
(203, 'SQL Fundamentals', 2);

-- Insert sample enrollments
INSERT INTO Enrollment (enrollment_id, student_id, course_id, enrollment_date) VALUES
(1, 101, 201, '2026-12-01'),
(2, 102, 202, '2026-12-02'),
(3, 103, 201, '2026-12-03'),
(4, 101, 203, '2026-12-04');

-- Display each table to verify the inserted records.
SELECT * FROM Student ORDER BY student_id;
SELECT * FROM Course ORDER BY course_id;
SELECT * FROM Enrollment ORDER BY enrollment_id;

-- Join all three tables to show which student enrolled in which course.
SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_date
FROM Enrollment e
INNER JOIN Student s ON e.student_id = s.student_id
INNER JOIN Course c ON e.course_id = c.course_id
ORDER BY e.enrollment_id;
