-- Assignment 5 - Question 3
-- Run Question 1 and Question 2 first.
USE hcl_assignment5_db;

-- 1. WHERE: find the student with Student ID 104.
SELECT student_id, student_name, email
FROM Student
WHERE student_id = 104;

-- 2. IN: show selected courses whose IDs are in this list.
SELECT course_id, course_name
FROM Course
WHERE course_id IN (201, 203, 205)
ORDER BY course_id;

-- 3. BETWEEN: show students with IDs from 103 through 107 (inclusive).
SELECT student_id, student_name
FROM Student
WHERE student_id BETWEEN 103 AND 107
ORDER BY student_id;

-- 4. LIKE: find student names that begin with the letter A.
SELECT student_id, student_name
FROM Student
WHERE student_name LIKE 'A%'
ORDER BY student_id;
