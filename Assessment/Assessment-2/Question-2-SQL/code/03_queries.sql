
USE course_enrollment_db;


SELECT *
FROM Student
WHERE department = 'Computer Science';


SELECT *
FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;


SELECT
    s.student_id,
    s.student_name,
    COUNT(e.course_id) AS total_courses
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(e.course_id) > 1;


-- Detailed list of those students and their courses

SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    e.status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
WHERE s.student_id IN (
    SELECT student_id
    FROM Enrollment
    GROUP BY student_id
    HAVING COUNT(course_id) > 1
)
ORDER BY s.student_name;


SELECT
    s.student_id,
    s.student_name,
    e.enrollment_id,
    e.course_id,
    e.enrollment_date
FROM Student s
LEFT JOIN Enrollment e
    ON s.student_id = e.student_id
ORDER BY s.student_id;


SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
LEFT JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
ORDER BY total_enrollments DESC;


SELECT
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
INNER JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;


SELECT
    SUM(amount) AS total_successful_revenue
FROM Payment
WHERE payment_status = 'Successful';


CREATE OR REPLACE VIEW StudentCoursePaymentView AS
SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.payment_status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
INNER JOIN Payment p
    ON e.enrollment_id = p.enrollment_id;


-- Display the view

SELECT *
FROM StudentCoursePaymentView;

CREATE INDEX idx_enrollment_student_id
ON Enrollment(student_id);


-- Verify index

SHOW INDEX FROM Enrollment;


START TRANSACTION;

UPDATE Enrollment
SET status = 'Completed'
WHERE enrollment_id = 1001;

COMMIT;

-- Verify committed change

SELECT *
FROM Enrollment
WHERE enrollment_id = 1001;


START TRANSACTION;

UPDATE Enrollment
SET status = 'Cancelled'
WHERE enrollment_id = 1002;

-- Check temporary change before rollback

SELECT *
FROM Enrollment
WHERE enrollment_id = 1002;

ROLLBACK;

-- Verify original status is restored

SELECT *
FROM Enrollment
WHERE enrollment_id = 1002;


SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    p.amount,
    p.payment_status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
INNER JOIN Payment p
    ON e.enrollment_id = p.enrollment_id
WHERE p.payment_status IN ('Pending', 'Failed')
ORDER BY s.student_id;


SELECT
    payment_status,
    COUNT(*) AS total_transactions,
    SUM(amount) AS total_amount
FROM Payment
GROUP BY payment_status;


-- Insert a temporary student
INSERT INTO Student
(student_id, student_name, department, email, admission_date)
VALUES
(999, 'Test Student', 'Testing', 'teststudent@gmail.com', '2026-02-10');

-- Read the temporary student
SELECT *
FROM Student
WHERE student_id = 999;

-- Delete the temporary student
DELETE FROM Student
WHERE student_id = 999;

-- Verify that the student was deleted
SELECT *
FROM Student
WHERE student_id = 999;


