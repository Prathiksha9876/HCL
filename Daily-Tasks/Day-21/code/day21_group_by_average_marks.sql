-- Day 21: Calculate average marks per course using GROUP BY
-- MySQL 8

CREATE DATABASE IF NOT EXISTS student_course_db;
USE student_course_db;

-- Separate marks table; existing Day 19/20 tables remain unchanged.
CREATE TABLE IF NOT EXISTS CourseMarks (
    record_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    student_name VARCHAR(100) NOT NULL,
    course_id INT NOT NULL,
    course_name VARCHAR(100) NOT NULL,
    marks DECIMAL(5, 2) NOT NULL
);

-- Insert sample data only if these record IDs do not already exist.
INSERT IGNORE INTO CourseMarks
    (record_id, student_id, student_name, course_id, course_name, marks)
VALUES
    (1, 101, 'Rahul', 1, 'Java Full Stack', 85.00),
    (2, 102, 'Priya', 1, 'Java Full Stack', 95.00),
    (3, 103, 'Arun', 2, 'Python Programming', 80.00),
    (4, 104, 'Meena', 2, 'Python Programming', 84.00),
    (5, 105, 'Kiran', 3, 'SQL Fundamentals', 88.00);

-- Display the average marks for each course.
SELECT
    course_id,
    course_name,
    ROUND(AVG(marks), 2) AS average_marks
FROM CourseMarks
GROUP BY course_id, course_name
ORDER BY course_id;
