-- Day 22: Demonstrate COMMIT and ROLLBACK safely
-- MySQL 8
-- This exercise uses a separate test database and an InnoDB table.

CREATE DATABASE IF NOT EXISTS hcl_tcl_test_db;
USE hcl_tcl_test_db;

CREATE TABLE IF NOT EXISTS TransactionDemo (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    marks DECIMAL(5, 2) NOT NULL
) ENGINE = InnoDB;

-- Ensure the starting row exists without resetting an existing value.
INSERT IGNORE INTO TransactionDemo (student_id, student_name, marks)
VALUES (101, 'Test Student', 80.00);

-- Check the starting value.
SELECT * FROM TransactionDemo WHERE student_id = 101;

-- Transaction 1: update and permanently save using COMMIT.
START TRANSACTION;

UPDATE TransactionDemo
SET marks = 95.00
WHERE student_id = 101;

COMMIT;

-- Verify that the committed value is 95.00.
SELECT * FROM TransactionDemo WHERE student_id = 101;

-- Transaction 2: make another update, then undo it using ROLLBACK.
START TRANSACTION;

UPDATE TransactionDemo
SET marks = 40.00
WHERE student_id = 101;

-- Before rollback, this query shows the uncommitted value in this session.
SELECT * FROM TransactionDemo WHERE student_id = 101;

ROLLBACK;

-- The value returns to the last committed value: 95.00.
SELECT * FROM TransactionDemo WHERE student_id = 101;
