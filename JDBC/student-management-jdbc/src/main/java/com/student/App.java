package com.student;

import java.util.List;
import java.util.Scanner;

public class App {

    private static final Scanner sc = new Scanner(System.in);
    private static final StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt("Choice");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewAllStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 0:
                    System.out.println("Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        sc.close();
    }

    // Add Student
    private static void addStudent() {

        System.out.println("\n--- Add Student ---");

        String name = readNonBlank("Enter full name: ");
        String email = readNonBlank("Enter email: ");
        String phone = readNonBlank("Enter phone: ");
        int age = readInt("Enter age: ");
        int courseId = readInt("Enter course ID: ");

        if (age <= 0 || age > 120 || courseId <= 0) {
            System.out.println("Invalid age or course ID.");
            return;
        }

        Student student = new Student(name, email, phone, age, courseId);

        if (dao.addStudent(student)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Unable to add student.");
        }
    }

    // View All Students
    private static void viewAllStudents() {

        System.out.println("\n--- All Students ---");

        List<Student> students = dao.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            System.out.println("--------------------------");
            System.out.println(student);
        }
    }

    // Search Student
    private static void searchStudent() {

        System.out.println("\n--- Search Student ---");

        int id = readInt("Enter student ID: ");

        if (id <= 0) {
            System.out.println("Invalid student ID.");
            return;
        }

        Student student = dao.findById(id);

        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student not found.");
        }
    }

    // Update Student
    private static void updateStudent() {

        System.out.println("\n--- Update Student ---");

        int id = readInt("Enter student ID to update: ");

        if (id <= 0) {
            System.out.println("Invalid student ID.");
            return;
        }

        Student existing = dao.findById(id);

        if (existing == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Current details:");
        System.out.println(existing);

        String name = readNonBlank("Enter new name: ");
        String email = readNonBlank("Enter new email: ");
        String phone = readNonBlank("Enter new phone: ");
        int age = readInt("Enter new age: ");
        int courseId = readInt("Enter new course ID: ");

        if (age <= 0 || age > 120 || courseId <= 0) {
            System.out.println("Invalid age or course ID.");
            return;
        }

        Student updated = new Student(
                id, name, email, phone, age, courseId
        );

        if (dao.updateStudent(updated)) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Unable to update student.");
        }
    }

    // Delete Student
    private static void deleteStudent() {

        System.out.println("\n--- Delete Student ---");

        int id = readInt("Enter student ID to delete: ");

        if (id <= 0) {
            System.out.println("Invalid student ID.");
            return;
        }

        Student existing = dao.findById(id);

        if (existing == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println(existing);

        System.out.print("Are you sure you want to delete? (Y/N): ");

        String confirmation = sc.nextLine().trim();

        if (confirmation.equalsIgnoreCase("Y")) {

            if (dao.deleteStudent(id)) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Unable to delete student.");
            }

        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    // Read integer safely
    private static int readInt(String message) {

        while (true) {
            System.out.print(message + ": ");

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Prevent blank inputs
    private static String readNonBlank(String message) {

        while (true) {
            System.out.print(message);

            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be blank.");
        }
    }
}