-- Assignment 5 - Question 5
-- Run Question 1, Question 2, and Question 4 first.
-- Question 4 creates the sample enrollments used in this report.
USE hcl_assignment5_db;

-- Add a marks column to Enrollment.
-- Run this ALTER TABLE statement only once.
ALTER TABLE Enrollment
ADD COLUMN marks DECIMAL(5,2) NOT NULL DEFAULT 0.00;

-- Assign sample marks to each enrollment.
UPDATE Enrollment SET marks = 85.00 WHERE enrollment_id = 1;
UPDATE Enrollment SET marks = 78.00 WHERE enrollment_id = 2;
UPDATE Enrollment SET marks = 90.00 WHERE enrollment_id = 3;
UPDATE Enrollment SET marks = 88.00 WHERE enrollment_id = 4;
UPDATE Enrollment SET marks = 92.00 WHERE enrollment_id = 5;
UPDATE Enrollment SET marks = 81.00 WHERE enrollment_id = 6;
UPDATE Enrollment SET marks = 76.00 WHERE enrollment_id = 7;
UPDATE Enrollment SET marks = 95.00 WHERE enrollment_id = 8;
UPDATE Enrollment SET marks = 89.00 WHERE enrollment_id = 9;
UPDATE Enrollment SET marks = 84.00 WHERE enrollment_id = 10;

-- Course-wise report:
-- COUNT gives number of enrolled students.
-- AVG gives average marks for that course.
-- HAVING keeps courses with at least 2 enrollments.
SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_students,
    ROUND(AVG(e.marks), 2) AS average_marks
FROM Course c
INNER JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) >= 2
ORDER BY c.course_id;
