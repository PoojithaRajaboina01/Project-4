package com.example;

public class Student {

    private int studentId;
    private String name;
    private String course;
    private int year;

    // REQUIRED for XML constructor injection
    public Student(int studentId, String name, String course, int year) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.year = year;
    }

    public void display() {
        System.out.println(studentId + " " + name + " " + course + " " + year);
    }
}