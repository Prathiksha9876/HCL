# Day 22 – COMMIT and ROLLBACK

## Objective
Demonstrate transaction control using `COMMIT` and `ROLLBACK` in a separate, safe MySQL test database.

## Concepts covered
- `START TRANSACTION` begins a transaction.
- `COMMIT` permanently saves the changes made in the current transaction.
- `ROLLBACK` cancels the uncommitted changes made in the current transaction.
- InnoDB supports transactions in MySQL.

## Project structure
- `code/day22_commit_rollback.sql` – Creates an isolated test database and demonstrates both commands.
- `output/output.txt` – Expected values after the commit and rollback demonstrations.

## How to run safely
1. Open MySQL Workbench or another MySQL 8 client.
2. Run only `code/day22_commit_rollback.sql`.
3. The script uses the separate database `hcl_tcl_test_db` and an InnoDB table named `TransactionDemo`.
4. It does not update or delete data in the Student/Course project database.
5. Review the final SELECT result and compare it with `output/output.txt`.

## Expected behaviour
- The first transaction changes the marks from 80 to 95 and commits the change.
- The second transaction changes the marks from 95 to 40, then rolls back.
- The final value remains 95 because the second change was not committed.

**Important:** Run this exercise only in the dedicated test database created by this script.
