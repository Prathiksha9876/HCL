# Assignment 5 – Question 5: Course-wise Aggregate Report

## Question

**Use GROUP BY, HAVING, COUNT, and AVG to produce a course-wise report.**

## What You Are Asked to Do

Prepare a report that summarizes enrollment and student performance for each course.

### Tasks

1. Use the `Enrollment` table and related `Student` and `Course` tables.
2. Use `COUNT` to calculate how many students are enrolled in each course.
3. Use `GROUP BY` to produce one summary row for each course.
4. Use `HAVING` to filter the grouped report, for example to show only courses with at least 2 enrollments.
5. Use `AVG` to calculate the average marks for each course.
6. Display the course name, enrollment count, and average marks in the report.

**Data requirement:** To calculate average marks, make sure the database has a numeric marks value associated with each student-course enrollment (for example, an `marks` column in `Enrollment`). Insert sample marks before running the report.

## Expected Submission

- SQL file: The course-wise report query using GROUP BY, HAVING, COUNT, and AVG, plus any required sample-data changes.
- Output file: Actual report results from MySQL.

## Completion Checklist

- [ ] Enrollment count calculated with COUNT.
- [ ] Results grouped course-wise using GROUP BY.
- [ ] HAVING used to filter grouped results.
- [ ] Average marks calculated using AVG.
- [ ] Course-wise report displayed and saved in this Question-5 folder.
