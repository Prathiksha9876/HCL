-- Assignment 5 - Question 4
-- Run Question 1 and Question 2 first.
USE hcl_assignment5_db;

-- Add enrollment records for students 104-109.
-- Student 110 intentionally has no enrollment to demonstrate LEFT JOIN.
INSERT IGNORE INTO Enrollment
    (enrollment_id, student_id, course_id, enrollment_date)
VALUES
    (5, 104, 201, '2026-12-05'),
    (6, 105, 202, '2026-12-06'),
    (7, 106, 201, '2026-12-07'),
    (8, 107, 203, '2026-12-08'),
    (9, 108, 202, '2026-12-09'),
    (10, 109, 201, '2026-12-10');

-- 1. INNER JOIN: show only students who have an enrollment.
SELECT
    s.student_id,
    s.student_name,
    c.course_id,
    c.course_name,
    e.enrollment_date
FROM Student s
INNER JOIN Enrollment e ON s.student_id = e.student_id
INNER JOIN Course c ON e.course_id = c.course_id
ORDER BY e.enrollment_id;

-- 2. LEFT JOIN: show every student, even if they have no enrollment.
SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_date
FROM Student s
LEFT JOIN Enrollment e ON s.student_id = e.student_id
LEFT JOIN Course c ON e.course_id = c.course_id
ORDER BY s.student_id, e.enrollment_id;
