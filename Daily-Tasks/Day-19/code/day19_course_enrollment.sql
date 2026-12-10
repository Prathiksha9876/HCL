-- Day 19: Create Course and Enrollment tables
-- MySQL 8

CREATE DATABASE IF NOT EXISTS student_course_db;
USE student_course_db;

-- Prerequisite parent table for the student foreign key.
CREATE TABLE IF NOT EXISTS Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL
);

-- Parent table: one course can have multiple enrollments.
CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    duration_months INT NOT NULL
);

-- Child/junction table: connects students and courses.
CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    CONSTRAINT fk_enrollment_student
        FOREIGN KEY (student_id) REFERENCES Student(student_id),
    CONSTRAINT fk_enrollment_course
        FOREIGN KEY (course_id) REFERENCES Course(course_id)
);

-- Sample records
INSERT INTO Student (student_id, student_name) VALUES
(101, 'Rahul'),
(102, 'Priya'),
(103, 'Arun');

INSERT INTO Course (course_id, course_name, duration_months) VALUES
(1, 'Java Full Stack', 6),
(2, 'Python Programming', 4),
(3, 'SQL Fundamentals', 2);

INSERT INTO Enrollment (enrollment_id, student_id, course_id, enrollment_date) VALUES
(1001, 101, 1, '2026-12-01'),
(1002, 102, 2, '2026-12-02'),
(1003, 103, 1, '2026-12-03'),
(1004, 101, 3, '2026-12-04');

-- Verify the created tables and sample rows.
SHOW TABLES;
SELECT * FROM Course;
SELECT * FROM Enrollment;
