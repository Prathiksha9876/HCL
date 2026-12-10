# Assignment 5 – Question 6: Transaction using COMMIT and ROLLBACK

## Question

**Demonstrate a transaction using COMMIT and ROLLBACK in a test database.**

## What You Are Asked to Do

Create a small, separate test database and demonstrate what happens when a transaction is saved and when it is cancelled.

### Tasks

1. Create a test database for this demonstration. Do not perform the experiment on important project data.
2. Create a sample table using the InnoDB storage engine.
3. Insert sample records and display the initial values.
4. Start a transaction and make a change to a record.
5. Use `COMMIT` to permanently save one change, then verify the saved value.
6. Start another transaction and make a different change.
7. Use `ROLLBACK` to cancel that change.
8. Display the final records and verify that the committed change remains while the rolled-back change does not.

Keep the demonstration self-contained in the test database.

## Expected Submission

- SQL file: Test database setup and statements demonstrating START TRANSACTION, COMMIT, and ROLLBACK.
- Output file: Actual results showing the initial, committed, and final values.

## Completion Checklist

- [ ] Separate test database created.
- [ ] InnoDB test table created.
- [ ] Initial records displayed.
- [ ] COMMIT demonstrated and verified.
- [ ] ROLLBACK demonstrated and verified.
- [ ] Final records displayed.
- [ ] SQL code and actual output saved in this Question-6 folder.
