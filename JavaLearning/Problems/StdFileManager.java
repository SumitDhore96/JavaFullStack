import java.util.*;
import java.io.*;

class Student {

    String id;
    String name;
    String email;
    String course;

    // Constructor
    Student(String id, String name, String email, String course) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    // Display student details
    void display() {

        System.out.println("Student ID : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Email      : " + email);
        System.out.println("Course     : " + course);

        System.out.println("---------------------------");
    }

    // Convert student details into CSV format
    String toFileString() {

        return id + "," + name + "," + email + "," + course;
    }
}

public class StdFileManager {

    static final String FILE_NAME = "students.txt";

    // Method to read all records from file
    static ArrayList<Student> readRecords() throws IOException {

        ArrayList<Student> students = new ArrayList<>();

        File file = new File(FILE_NAME);

        // Handle missing file
        if (!file.exists()) {
            return students;
        }

        BufferedReader br = new BufferedReader(
            new FileReader(file)
        );

        String line;

        while ((line = br.readLine()) != null) {

            String data[] = line.split(",", -1);

            if (data.length == 4) {

                Student s = new Student(
                    data[0],
                    data[1],
                    data[2],
                    data[3]
                );

                students.add(s);

            } else {

                System.out.println("Skipping invalid record: " + line);
            }
        }

        br.close();

        return students;
    }

    // Method to add student record
    static void addRecord(Scanner sc) {

        try {

            System.out.print("Enter Student ID: ");
            String id = sc.nextLine().trim();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter Email: ");
            String email = sc.nextLine().trim();

            System.out.print("Enter Course: ");
            String course = sc.nextLine().trim();

            // Validate blank fields
            if (id.isEmpty() || name.isEmpty() ||
                email.isEmpty() || course.isEmpty()) {

                System.out.println("All fields are required!");
                return;
            }

            // Reject commas because this exercise uses simple CSV
            if (id.contains(",") || name.contains(",") ||
                email.contains(",") || course.contains(",")) {

                System.out.println("Commas are not allowed in fields!");
                return;
            }

            // Check duplicate ID
            ArrayList<Student> students = readRecords();

            for (Student s : students) {

                if (s.id.equalsIgnoreCase(id)) {

                    System.out.println("Student ID already exists!");
                    return;
                }
            }

            // Append mode: true prevents overwriting
            FileWriter fw = new FileWriter(FILE_NAME, true);

            fw.write(
                new Student(id, name, email, course).toFileString()
                + System.lineSeparator()
            );

            fw.close();

            System.out.println("Record saved successfully!");

        } catch (IOException e) {

            System.out.println("File error: " + e.getMessage());
        }
    }

    // Method to view all records
    static void viewRecords() {

        try {

            ArrayList<Student> students = readRecords();

            if (students.isEmpty()) {

                System.out.println("No student records found!");
                return;
            }

            System.out.println("\n===== ALL STUDENT RECORDS =====");

            for (Student s : students) {

                s.display();
            }

        } catch (IOException e) {

            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Method to search student by ID
    static void searchRecord(Scanner sc) {

        System.out.print("Enter Student ID to search: ");

        String searchId = sc.nextLine().trim();

        if (searchId.isEmpty()) {

            System.out.println("Student ID cannot be blank!");
            return;
        }

        try {

            ArrayList<Student> students = readRecords();

            boolean found = false;

            for (Student s : students) {

                if (s.id.equalsIgnoreCase(searchId)) {

                    System.out.println("\nStudent Found!");

                    s.display();

                    found = true;
                    break;
                }
            }

            if (!found) {

                System.out.println("Student not found!");
            }

        } catch (IOException e) {

            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Method to display menu
    static void displayMenu() {

        System.out.println("\n===== STUDENT RECORD FILE MANAGER =====");

        System.out.println("1. Add Record");
        System.out.println("2. View All Records");
        System.out.println("3. Search by ID");
        System.out.println("4. Exit");

        System.out.print("Enter your choice: ");
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read file when application starts
        try {

            ArrayList<Student> students = readRecords();

            System.out.println("Student Record File Manager Started!");

            System.out.println(
                "Existing Records: " + students.size()
            );

        } catch (IOException e) {

            System.out.println("Unable to read file: " + e.getMessage());
        }

        int choice = 0;

        do {

            displayMenu();

            try {

                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Enter a number.");
                continue;
            }

            switch (choice) {

                case 1:
                    addRecord(sc);
                    break;

                case 2:
                    viewRecords();
                    break;

                case 3:
                    searchRecord(sc);
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
