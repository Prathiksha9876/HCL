
USE course_enrollment_db;

-- ============================================
-- 1. INSERT 10 STUDENTS
-- ============================================

INSERT INTO Student
(student_id, student_name, department, email, admission_date)
VALUES
(101, 'Rahul', 'Computer Science', 'rahul@gmail.com', '2025-06-10'),
(102, 'Priya', 'Information Technology', 'priya@gmail.com', '2025-06-12'),
(103, 'Arun', 'Mechanical', 'arun@gmail.com', '2025-06-15'),
(104, 'Divya', 'Computer Science', 'divya@gmail.com', '2025-06-18'),
(105, 'Karthik', 'Electronics', 'karthik@gmail.com', '2025-06-20'),
(106, 'Sneha', 'Information Technology', 'sneha@gmail.com', '2025-06-22'),
(107, 'Vijay', 'Mechanical', 'vijay@gmail.com', '2025-06-25'),
(108, 'Anjali', 'Computer Science', 'anjali@gmail.com', '2025-06-28'),
(109, 'Ravi', 'Electronics', 'ravi@gmail.com', '2025-07-01'),
(110, 'Meena', 'Information Technology', 'meena@gmail.com', '2025-07-05');

-- ============================================
-- 2. INSERT 5 COURSES
-- ============================================

INSERT INTO Course
(course_id, course_name, category, course_fee)
VALUES
(201, 'Java Full Stack', 'Programming', 15000.00),
(202, 'Python Programming', 'Programming', 10000.00),
(203, 'Database Management', 'Database', 8000.00),
(204, 'Web Development', 'Development', 18000.00),
(205, 'Data Science', 'Analytics', 20000.00);

-- ============================================
-- 3. INSERT 15 ENROLLMENTS
-- ============================================

INSERT INTO Enrollment
(enrollment_id, student_id, course_id, enrollment_date, status)
VALUES
(1001, 101, 201, '2026-01-05', 'Enrolled'),
(1002, 101, 203, '2026-01-07', 'Enrolled'),
(1003, 102, 201, '2026-01-08', 'Completed'),
(1004, 102, 202, '2026-01-10', 'Enrolled'),
(1005, 103, 203, '2026-01-12', 'Enrolled'),
(1006, 104, 204, '2026-01-15', 'Completed'),
(1007, 104, 201, '2026-01-17', 'Enrolled'),
(1008, 105, 202, '2026-01-18', 'Enrolled'),
(1009, 106, 205, '2026-01-20', 'Enrolled'),
(1010, 106, 201, '2026-01-22', 'Completed'),
(1011, 107, 203, '2026-01-25', 'Enrolled'),
(1012, 108, 205, '2026-01-27', 'Completed'),
(1013, 108, 204, '2026-01-29', 'Enrolled'),
(1014, 109, 202, '2026-02-01', 'Enrolled'),
(1015, 110, 201, '2026-02-03', 'Enrolled');

-- ============================================
-- 4. INSERT 15 CORRESPONDING PAYMENTS
-- ============================================

INSERT INTO Payment
(payment_id, enrollment_id, amount, payment_date, payment_status)
VALUES
(5001, 1001, 15000.00, '2026-01-05', 'Successful'),
(5002, 1002, 8000.00, '2026-01-07', 'Successful'),
(5003, 1003, 15000.00, '2026-01-08', 'Successful'),
(5004, 1004, 10000.00, '2026-01-10', 'Pending'),
(5005, 1005, 8000.00, '2026-01-12', 'Successful'),
(5006, 1006, 18000.00, '2026-01-15', 'Successful'),
(5007, 1007, 15000.00, '2026-01-17', 'Failed'),
(5008, 1008, 10000.00, '2026-01-18', 'Successful'),
(5009, 1009, 20000.00, '2026-01-20', 'Pending'),
(5010, 1010, 15000.00, '2026-01-22', 'Successful'),
(5011, 1011, 8000.00, '2026-01-25', 'Successful'),
(5012, 1012, 20000.00, '2026-01-27', 'Successful'),
(5013, 1013, 18000.00, '2026-01-29', 'Pending'),
(5014, 1014, 10000.00, '2026-02-01', 'Successful'),
(5015, 1015, 15000.00, '2026-02-03', 'Successful');

-- ============================================
-- 5. VERIFY INSERTED RECORDS
-- ============================================

SELECT * FROM Student;
SELECT * FROM Course;
SELECT * FROM Enrollment;
SELECT * FROM Payment;

-- Check record counts
SELECT COUNT(*) AS total_students FROM Student;
SELECT COUNT(*) AS total_courses FROM Course;
SELECT COUNT(*) AS total_enrollments FROM Enrollment;
SELECT COUNT(*) AS total_payments FROM Payment;
