-- Day 20: List student names with their course names using INNER JOIN
-- MySQL 8

CREATE DATABASE IF NOT EXISTS student_course_db;
USE student_course_db;

-- Create the tables if Day 19 has not been run yet.
CREATE TABLE IF NOT EXISTS Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    duration_months INT NOT NULL
);

CREATE TABLE IF NOT EXISTS Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    CONSTRAINT fk_enrollment_student
        FOREIGN KEY (student_id) REFERENCES Student(student_id),
    CONSTRAINT fk_enrollment_course
        FOREIGN KEY (course_id) REFERENCES Course(course_id)
);

-- Insert sample rows only when the tables are empty.
INSERT IGNORE INTO Student (student_id, student_name) VALUES
(101, 'Rahul'),
(102, 'Priya'),
(103, 'Arun');

INSERT IGNORE INTO Course (course_id, course_name, duration_months) VALUES
(1, 'Java Full Stack', 6),
(2, 'Python Programming', 4),
(3, 'SQL Fundamentals', 2);

INSERT IGNORE INTO Enrollment (enrollment_id, student_id, course_id, enrollment_date) VALUES
(1001, 101, 1, '2026-12-01'),
(1002, 102, 2, '2026-12-02'),
(1003, 103, 1, '2026-12-03'),
(1004, 101, 3, '2026-12-04');

-- Display student names and their enrolled course names.
SELECT
    s.student_name,
    c.course_name
FROM Student AS s
INNER JOIN Enrollment AS e
    ON s.student_id = e.student_id
INNER JOIN Course AS c
    ON e.course_id = c.course_id
ORDER BY s.student_id, c.course_id;
