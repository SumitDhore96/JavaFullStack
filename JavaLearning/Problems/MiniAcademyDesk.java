import java.util.Scanner;

public class MiniAcademyDesk {
    private static final int MAX_STUDENTS = 20;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] studentNames = new String[MAX_STUDENTS];
        String[] courseNames = new String[MAX_STUDENTS];
        int count = 0;

        while (true) {
            displayMenu();
            System.out.print("Enter your choice: ");
            String input = scanner.nextLine().trim();

            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 7.");
                continue;
            }

            switch (choice) {
                case 1:
                    count = addStudent(scanner, studentNames, courseNames, count);
                    break;
                case 2:
                    listStudents(studentNames, courseNames, count);
                    break;
                case 3:
                    searchStudent(scanner, studentNames, courseNames, count);
                    break;
                case 4:
                    System.out.println("Total enrolled students: " + count);
                    break;
                case 5:
                    updateCourse(scanner, studentNames, courseNames, count);
                    break;
                case 6:
                    count = deleteStudent(scanner, studentNames, courseNames, count);
                    break;
                case 7:
                    System.out.println("Exiting Mini Academy Student Desk. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please select an option from 1 to 7.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n--- Mini Academy Student Desk ---");
        System.out.println("1. Add Student");
        System.out.println("2. List Students");
        System.out.println("3. Search by Name");
        System.out.println("4. Count Students");
        System.out.println("5. Update Course (Extension)");
        System.out.println("6. Delete Student (Extension)");
        System.out.println("7. Exit");
    }

    private static int addStudent(Scanner scanner, String[] names, String[] courses, int count) {
        if (count >= MAX_STUDENTS) {
            System.out.println("Error: Student list is full (maximum " + MAX_STUDENTS + " students).");
            return count;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Student name cannot be blank.");
            return count;
        }

        if (findStudentIndex(names, count, name) != -1) {
            System.out.println("Error: Student '" + name + "' already exists.");
            return count;
        }

        System.out.print("Enter course name: ");
        String course = scanner.nextLine().trim();
        if (course.isEmpty()) {
            System.out.println("Error: Course name cannot be blank.");
            return count;
        }

        names[count] = name;
        courses[count] = course;
        System.out.println("Student added successfully.");
        return count + 1;
    }

    private static void listStudents(String[] names, String[] courses, int count) {
        if (count == 0) {
            System.out.println("The student list is currently empty.");
            return;
        }

        System.out.println("\nS.No. | Student Name         | Course");
        System.out.println("-----------------------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-5d | %-20s | %s%n", (i + 1), names[i], courses[i]);
        }
    }

    private static void searchStudent(Scanner scanner, String[] names, String[] courses, int count) {
        if (count == 0) {
            System.out.println("The student list is currently empty.");
            return;
        }

        System.out.print("Enter student name to search: ");
        String query = scanner.nextLine().trim();
        if (query.isEmpty()) {
            System.out.println("Error: Search name cannot be blank.");
            return;
        }

        int index = findStudentIndex(names, count, query);
        if (index != -1) {
            System.out.println("Match found -> Name: " + names[index] + " | Course: " + courses[index]);
        } else {
            System.out.println("No student found with the name '" + query + "'.");
        }
    }

    // Extension: Update a student's course
    private static void updateCourse(Scanner scanner, String[] names, String[] courses, int count) {
        if (count == 0) {
            System.out.println("The student list is currently empty.");
            return;
        }

        System.out.print("Enter student name to update course: ");
        String name = scanner.nextLine().trim();
        int index = findStudentIndex(names, count, name);

        if (index == -1) {
            System.out.println("No student found with the name '" + name + "'.");
            return;
        }

        System.out.print("Enter new course name: ");
        String newCourse = scanner.nextLine().trim();
        if (newCourse.isEmpty()) {
            System.out.println("Error: Course name cannot be blank.");
            return;
        }

        courses[index] = newCourse;
        System.out.println("Course updated successfully for " + names[index] + ".");
    }

    // Extension: Delete a student and shift remaining array elements left
    private static int deleteStudent(Scanner scanner, String[] names, String[] courses, int count) {
        if (count == 0) {
            System.out.println("The student list is currently empty.");
            return count;
        }

        System.out.print("Enter student name to delete: ");
        String name = scanner.nextLine().trim();
        int index = findStudentIndex(names, count, name);

        if (index == -1) {
            System.out.println("No student found with the name '" + name + "'.");
            return count;
        }

        for (int i = index; i < count - 1; i++) {
            names[i] = names[i + 1];
            courses[i] = courses[i + 1];
        }
        names[count - 1] = null;
        courses[count - 1] = null;

        System.out.println("Student '" + name + "' deleted successfully.");
        return count - 1;
    }

    // Helper for case-insensitive lookup
    private static int findStudentIndex(String[] names, int count, String targetName) {
        for (int i = 0; i < count; i++) {
            if (names[i].equalsIgnoreCase(targetName)) {
                return i;
            }
        }
        return -1;
    }
}