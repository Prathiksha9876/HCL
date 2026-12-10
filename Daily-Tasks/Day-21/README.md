# Day 21 – GROUP BY and Average Marks Per Course

## Objective
Use the SQL `GROUP BY` clause and `AVG()` aggregate function to calculate the average student marks for each course.

## Concepts covered
- `GROUP BY` groups rows that have the same value.
- `AVG()` calculates the average of numeric values in each group.
- Column aliases make result headings easier to read.

## Project structure
- `code/day21_group_by_average_marks.sql` – MySQL 8 script with sample course marks and the grouped average query.
- `output/output.txt` – Expected result for the supplied sample data.

## How to run
1. Open MySQL Workbench or another MySQL 8 client.
2. Run `code/day21_group_by_average_marks.sql`.
3. Check the result against `output/output.txt`.

## Main query
```sql
SELECT
    course_name,
    AVG(marks) AS average_marks
FROM CourseMarks
GROUP BY course_id, course_name
ORDER BY course_id;
```

The sample uses a separate `CourseMarks` table so it does not change the Student, Course, or Enrollment tables used in Days 19 and 20.
