
# Question 2 – Online Course Enrollment and Analytics Management System

## Project Description

This project is developed as part of HCL Java Full Stack Training – Assessment 2.

The Online Course Enrollment and Analytics Management System uses MySQL 8 to manage students, courses, enrollments and payments.

## Technologies Used

- MySQL 8
- SQL
- MySQL Workbench

## Database Name

course_enrollment_db

## Database Tables

1. Student
2. Course
3. Enrollment
4. Payment

## Project Structure

Question-2-SQL/
│
├── code/
│   ├── 01_create_tables.sql
│   ├── 02_insert_data.sql
│   └── 03_queries.sql
│
├── output/
│   └── output.txt
│
└── README.md

## Implementation Details

### 1. Database Design
- Created four relational tables.
- Implemented Primary Keys and Foreign Keys.
- Applied UNIQUE, NOT NULL and CHECK constraints.

### 2. Data Insertion
- Inserted 10 student records.
- Inserted 5 course records.
- Inserted 15 enrollment records.
- Inserted 15 payment records.

### 3. SQL Operations
- WHERE
- BETWEEN
- INNER JOIN
- LEFT JOIN
- GROUP BY
- COUNT
- HAVING
- SUM

### 4. Advanced SQL
- Created a database VIEW.
- Created an INDEX.
- Implemented COMMIT and ROLLBACK.
- Identified students with incomplete payments.
- Demonstrated CRUD operations.

## Expected Results

- Student and course information can be retrieved.
- Students enrolled in multiple courses can be identified.
- Course-wise enrollment statistics can be generated.
- Successful payment revenue can be calculated.
- Pending and failed payments can be identified.
- Transactions can be committed or rolled back.

## How to Execute

Execute the SQL files in this order:

1. 01_create_tables.sql
2. 02_insert_data.sql
3. 03_queries.sql

Select the course_enrollment_db database before executing queries.

## Conclusion

The project demonstrates relational database design and practical SQL operations using MySQL 8.
