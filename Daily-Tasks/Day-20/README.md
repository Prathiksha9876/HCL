# Day 20 – INNER JOIN: Students and Courses

## Objective
Write an INNER JOIN query to display each student's name along with the course name they enrolled in.

## Concepts covered
- INNER JOIN returns only rows that have matching values in both joined tables.
- The `ON` clause specifies the condition used to match rows.
- Enrollment acts as the linking table between Student and Course.

## SQL file
- `code/day20_inner_join.sql` – Creates the database tables and sample rows if needed, then runs the INNER JOIN.
- `output/output.txt` – Expected query result.

## How to run
Run `code/day20_inner_join.sql` in MySQL 8.

## Join relationship
`Student.student_id = Enrollment.student_id` connects students to their enrollments.
`Enrollment.course_id = Course.course_id` connects each enrollment to a course.
