import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Scanner;

// Student class
class Student {

    int studentId;
    String name;
    String email;
    String course;

    // Constructor
    Student(int studentId, String name, String email, String course) {

        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    // Display student details
    void display() {

        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("-------------------------");
    }
}


// Main class
public class CourseEnrollment {

    static Scanner sc = new Scanner(System.in);

    // ArrayList stores students
    static ArrayList<Student> students = new ArrayList<>();

    // HashSet prevents duplicate emails
    static HashSet<String> emails = new HashSet<>();

    // HashMap searches students using ID
    static HashMap<Integer, Student> studentMap = new HashMap<>();

    // HashMap stores course-wise student count
    static HashMap<String, Integer> courseCount = new HashMap<>();


    // Add student method
    static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        // Check duplicate ID
        if (studentMap.containsKey(id)) {

            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Student Email: ");
        String email = sc.nextLine().trim();

        System.out.print("Enter Course Name: ");
        String course = sc.nextLine().trim();

        // Check blank values
        if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {

            System.out.println("Name, email and course cannot be blank!");
            return;
        }

        // Check duplicate email
        String emailKey = email.toLowerCase();

        if (emails.contains(emailKey)) {

            System.out.println("Email already exists!");
            return;
        }

        // Create student object
        Student s = new Student(id, name, email, course);

        // Add student to ArrayList
        students.add(s);

        // Add email to HashSet
        emails.add(emailKey);

        // Add student to HashMap
        studentMap.put(id, s);

        // Update course count
        String courseKey = course.toLowerCase();

        courseCount.put(
            courseKey,
            courseCount.getOrDefault(courseKey, 0) + 1
        );

        System.out.println("Student added successfully!");
    }


    // List all students method
    static void listStudents() {

        if (students.isEmpty()) {

            System.out.println("No students available.");
            return;
        }

        System.out.println("\n===== STUDENT LIST =====");

        for (Student s : students) {

            s.display();
        }
    }


    // Search student by ID method
    static void searchStudent() {

        System.out.print("Enter Student ID to search: ");
        int id = Integer.parseInt(sc.nextLine());

        if (studentMap.containsKey(id)) {

            System.out.println("\nStudent Found!");

            Student s = studentMap.get(id);

            s.display();
        }
        else {

            System.out.println("Student not found!");
        }
    }


    // Show total student count
    static void showCount() {

        System.out.println("Total Students: " + students.size());
    }


    // Course-wise student count
    static void showCourseCount() {

        if (courseCount.isEmpty()) {

            System.out.println("No course records available.");
            return;
        }

        System.out.println("\n===== COURSE-WISE COUNT =====");

        for (String course : courseCount.keySet()) {

            System.out.println(
                course + " : " + courseCount.get(course) + " students"
            );
        }
    }


    // Menu method
    static void showMenu() {

        System.out.println("\n===== COURSE ENROLMENT REGISTRY =====");
        System.out.println("1. Add Student");
        System.out.println("2. List All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Show Total Student Count");
        System.out.println("5. Show Course-wise Count");
        System.out.println("6. Exit");

        System.out.print("Enter your choice: ");
    }


    // Main method
    public static void main(String[] args) {

        int choice = 0;

        while (choice != 6) {

            showMenu();

            try {

                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        listStudents();
                        break;

                    case 3:
                        searchStudent();
                        break;

                    case 4:
                        showCount();
                        break;

                    case 5:
                        showCourseCount();
                        break;

                    case 6:
                        System.out.println("Exiting Program...");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            }
            catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");
            }
        }

        sc.close();
    }
}