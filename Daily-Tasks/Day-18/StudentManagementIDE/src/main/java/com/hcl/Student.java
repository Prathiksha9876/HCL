
package com.hcl;

public class Student {

    // Student details
    private int id;
    private String name;
    private String course;
    private double marks;

    // Default constructor
    public Student() {
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public double getMarks() {
        return marks;
    }

    // Display student details
    @Override
    public String toString() {
        return "Student ID: " + id +
               "\nName: " + name +
               "\nCourse: " + course +
               "\nMarks: " + marks;
    }
}
