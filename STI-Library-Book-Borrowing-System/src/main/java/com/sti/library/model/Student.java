package com.sti.library.model;

public class Student {
    private Long id;
    private String studentNumber;
    private String fullName;
    private String course;

    public Student() {}

    public Student(Long id, String studentNumber, String fullName, String course) {
        this.id = id;
        this.studentNumber = studentNumber;
        this.fullName = fullName;
        this.course = course;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStudentNumber() { return studentNumber; }
    public void setStudentNumber(String studentNumber) { this.studentNumber = studentNumber; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}
