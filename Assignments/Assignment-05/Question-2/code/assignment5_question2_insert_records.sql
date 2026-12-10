-- Assignment 5 - Question 2
-- Run Question 1 first. This script adds enough records to reach
-- at least 10 students and 5 courses in hcl_assignment5_db.
USE hcl_assignment5_db;

-- INSERT IGNORE makes this sample-data script safe to run again.
INSERT IGNORE INTO Student (student_id, student_name, email) VALUES
(104, 'Asha', 'asha@example.com'),
(105, 'Bala', 'bala@example.com'),
(106, 'Charan', 'charan@example.com'),
(107, 'Divya', 'divya@example.com'),
(108, 'Eshan', 'eshan@example.com'),
(109, 'Farah', 'farah@example.com'),
(110, 'Gokul', 'gokul@example.com');

INSERT IGNORE INTO Course (course_id, course_name, course_duration_months) VALUES
(204, 'Web Development', 4),
(205, 'Cloud Computing', 3);

-- Verify the total records.
SELECT * FROM Student ORDER BY student_id;
SELECT * FROM Course ORDER BY course_id;
SELECT COUNT(*) AS total_students FROM Student;
SELECT COUNT(*) AS total_courses FROM Course;
