
package com.hcl;

public class Student {

    // Student details
    private int studentId;
    private String studentName;
    private String department;
    private int semester;

    // Subject marks
    private double subject1Marks;
    private double subject2Marks;
    private double subject3Marks;

    // Constructor
    public Student(int studentId, String studentName,
                   String department, int semester,
                   double subject1Marks,
                   double subject2Marks,
                   double subject3Marks) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.semester = semester;
        this.subject1Marks = subject1Marks;
        this.subject2Marks = subject2Marks;
        this.subject3Marks = subject3Marks;
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getSemester() {
        return semester;
    }

    public double getSubject1Marks() {
        return subject1Marks;
    }

    public double getSubject2Marks() {
        return subject2Marks;
    }

    public double getSubject3Marks() {
        return subject3Marks;
    }

    // Calculate total marks
    public double getTotalMarks() {
        return subject1Marks + subject2Marks + subject3Marks;
    }

    // Calculate percentage
    public double getPercentage() {
        return (getTotalMarks() / 300.0) * 100;
    }

    // Display student details
    public void displayStudent() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Department: " + department);
        System.out.println("Semester: " + semester);

        System.out.println("Subject 1: " + subject1Marks);
        System.out.println("Subject 2: " + subject2Marks);
        System.out.println("Subject 3: " + subject3Marks);

        System.out.println("Total Marks: " + getTotalMarks());

        System.out.printf("Percentage: %.2f%%%n", getPercentage());

        System.out.println("----------------------------------");
    }
}
