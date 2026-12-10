-- Assignment 5 - Question 6
-- Demonstrate COMMIT and ROLLBACK in a separate test database.
-- This script does not modify hcl_assignment5_db or project tables.

CREATE DATABASE IF NOT EXISTS hcl_assignment5_transaction_test;
USE hcl_assignment5_transaction_test;

CREATE TABLE IF NOT EXISTS TransactionDemo (
    record_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    marks INT NOT NULL
) ENGINE = InnoDB;

-- Reset only this dedicated test table so the demonstration is repeatable.
DELETE FROM TransactionDemo;

INSERT INTO TransactionDemo (record_id, student_name, marks)
VALUES (1, 'Test Student', 70);

SELECT 'Initial value' AS stage, record_id, student_name, marks
FROM TransactionDemo;

-- Demonstration 1: COMMIT saves the change.
START TRANSACTION;
UPDATE TransactionDemo
SET marks = 95
WHERE record_id = 1;
COMMIT;

SELECT 'After COMMIT' AS stage, record_id, student_name, marks
FROM TransactionDemo;

-- Demonstration 2: ROLLBACK cancels the uncommitted change.
START TRANSACTION;
UPDATE TransactionDemo
SET marks = 40
WHERE record_id = 1;
ROLLBACK;

SELECT 'After ROLLBACK' AS stage, record_id, student_name, marks
FROM TransactionDemo;
