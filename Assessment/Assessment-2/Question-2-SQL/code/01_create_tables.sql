-- Create database
CREATE DATABASE IF NOT EXISTS course_enrollment_db;

-- Select database
USE course_enrollment_db;

-- Drop existing tables in child-to-parent order
DROP TABLE IF EXISTS Payment;
DROP TABLE IF EXISTS Enrollment;
DROP TABLE IF EXISTS Course;
DROP TABLE IF EXISTS Student;

-- ============================================
-- 1. STUDENT TABLE
-- ============================================

CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    admission_date DATE NOT NULL
);

-- ============================================
-- 2. COURSE TABLE
-- ============================================

CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,

    CHECK (course_fee >= 0)
);

-- ============================================
-- 3. ENROLLMENT TABLE
-- ============================================

CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,

    CONSTRAINT fk_enrollment_student
        FOREIGN KEY (student_id)
        REFERENCES Student(student_id),

    CONSTRAINT fk_enrollment_course
        FOREIGN KEY (course_id)
        REFERENCES Course(course_id),

    CHECK (status IN ('Enrolled', 'Completed', 'Cancelled'))
);

-- ============================================
-- 4. PAYMENT TABLE
-- ============================================

CREATE TABLE Payment (
    payment_id INT PRIMARY KEY,
    enrollment_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE NOT NULL,
    payment_status VARCHAR(20) NOT NULL,

    CONSTRAINT fk_payment_enrollment
        FOREIGN KEY (enrollment_id)
        REFERENCES Enrollment(enrollment_id),

    CHECK (amount >= 0),

    CHECK (
        payment_status IN ('Successful', 'Pending', 'Failed')
    )
);

-- ============================================
-- VERIFY TABLE CREATION
-- ============================================

SHOW TABLES;

DESCRIBE Student;
DESCRIBE Course;
DESCRIBE Enrollment;
DESCRIBE Payment;
