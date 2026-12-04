package com.hcl.day17;

public class Student {
    private String name;
    private int age;
    private String course;

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age
                + ", course='" + course + "'}";
    }
}
