# Day 19 – Course and Enrollment Tables

## Objective
Create relational tables for courses and student enrollments using primary keys and foreign keys.

## Concepts covered
- Primary key (PK): uniquely identifies each row.
- Foreign key (FK): connects a row to a matching row in another table.
- One-to-many relationship: one course can have many enrollment records; one student can have many enrollment records.

## Project structure
- `code/day19_course_enrollment.sql` – MySQL 8 script to create the tables and insert sample data.
- `output/output.txt` – Expected table structure and sample data.

## How to run
1. Open MySQL Workbench or your MySQL 8 client.
2. Run `code/day19_course_enrollment.sql`.
3. The script creates a `Student` table as a prerequisite if it does not already exist, then creates `Course` and `Enrollment`.
4. Review the expected results in `output/output.txt`.

## Key relationship
`Enrollment.student_id` references `Student.student_id`, and `Enrollment.course_id` references `Course.course_id`.
