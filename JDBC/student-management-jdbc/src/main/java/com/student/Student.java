package com.student;

public class Student {

    private int studentId;
    private String fullName;
    private String email;
    private String phone;
    private int age;
    private int courseId;

    // Constructor for adding a new student
    public Student(String fullName, String email, String phone, int age, int courseId) {
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.age = age;
        this.courseId = courseId;
    }

    // Constructor for retrieving an existing student
    public Student(int studentId, String fullName, String email,
                   String phone, int age, int courseId) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.age = age;
        this.courseId = courseId;
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public int getAge() {
        return age;
    }

    public int getCourseId() {
        return courseId;
    }

    // Setters
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    // Display student information
    @Override
    public String toString() {
        return "Student ID: " + studentId +
                "\nName: " + fullName +
                "\nEmail: " + email +
                "\nPhone: " + phone +
                "\nAge: " + age +
                "\nCourse ID: " + courseId;
    }
}