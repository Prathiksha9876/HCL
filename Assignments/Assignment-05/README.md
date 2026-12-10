# Assignment 5 – Student, Course, and Enrollment Database Design

## Question

**Design Student, Course, and Enrollment tables with primary keys and foreign-key relationships.**

## What You Are Asked to Do

Build the database structure for a student course-enrollment system. Your task is to create three related tables so that the database can store student details, available courses, and which students are enrolled in which courses.

### 1. Create the Student table

Create a table named `Student` to store each student's details.

Include suitable columns such as:
- Student ID
- Student name
- Email address

Choose the appropriate data types and make sure each student can be uniquely identified.

### 2. Create the Course table

Create a table named `Course` to store the courses offered.

Include suitable columns such as:
- Course ID
- Course name
- Course duration

Each course must have its own unique identifier.

### 3. Create the Enrollment table

Create a table named `Enrollment` to record which student has enrolled in which course.

Include suitable columns such as:
- Enrollment ID
- Student ID
- Course ID
- Enrollment date

This table must connect the Student and Course tables. Its student and course references must point to records that exist in the corresponding tables.

### 4. Define the table relationships

Set up the required primary-key and foreign-key constraints so that:
- Every Student record has a unique student identifier.
- Every Course record has a unique course identifier.
- Every Enrollment record has a unique enrollment identifier.
- An enrollment must refer to an existing student.
- An enrollment must refer to an existing course.

### 5. Insert sample records and verify the design

After creating the tables:

1. Insert at least 3 students into the Student table.
2. Insert at least 3 courses into the Course table.
3. Insert at least 4 enrollment records into the Enrollment table.
4. Use `SELECT *` queries to display the records in all three tables.
5. Verify that the student and course IDs used in Enrollment exist in their respective tables.

## Expected Submission

Complete the assignment using MySQL 8 and save the work in this structure:

```text
Assignment-05/
├── README.md
├── code/
│   └── assignment5_student_course_enrollment.sql
└── output/
    └── output.txt
```

- **README.md:** This question and its task breakdown.
- **SQL file:** Your CREATE TABLE statements, constraints, and INSERT statements.
- **output.txt:** Actual results captured after running the SQL script in MySQL 8.

## Completion Checklist

- [ ] Student table created.
- [ ] Course table created.
- [ ] Enrollment table created.
- [ ] Primary keys defined.
- [ ] Foreign keys defined in Enrollment.
- [ ] Sample student, course, and enrollment records inserted.
- [ ] All three tables displayed and checked.
- [ ] SQL script and actual output saved in the assignment folders.

**Important:** This assignment asks you to design and create the database tables and their relationships. The SQL implementation and execution evidence are part of your submission.
