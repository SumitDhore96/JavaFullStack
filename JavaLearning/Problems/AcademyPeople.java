
class Person {
    private String name;
    private String email;
    private String phone;

    // Constructor
    public Person(String name, String email, String phone) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank!");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be blank!");
        }

        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    // Display method
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }
}

// Student class
class Student extends Person {
    private int studentId;
    private String enrolledCourse;

    Student(String name, String email, String phone,
            int studentId, String enrolledCourse) {

        super(name, email, phone);

        this.studentId = studentId;
        this.enrolledCourse = enrolledCourse;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Student Details ---");
        super.displayDetails();
        System.out.println("Student ID: " + studentId);
        System.out.println("Enrolled Course: " + enrolledCourse);
    }
}

// Trainer class
class Trainer extends Person {
    private int trainerId;
    private String specialization;

    Trainer(String name, String email, String phone,
            int trainerId, String specialization) {

        super(name, email, phone);

        this.trainerId = trainerId;
        this.specialization = specialization;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Trainer Details ---");
        super.displayDetails();
        System.out.println("Trainer ID: " + trainerId);
        System.out.println("Specialization: " + specialization);
    }
}

// Main class
public class AcademyPeople {
    public static void main(String[] args) {

        try {
            // Creating two students
            Student s1 = new Student(
                "Sumit", "sumit@gmail.com", "9876543210",
                101, "Java"
            );

            Student s2 = new Student(
                "Rahul", "rahul@gmail.com", "9876543211",
                102, "Python"
            );

            // Creating two trainers
            Trainer t1 = new Trainer(
                "Lokesh", "lokesh@gmail.com", "9876543212",
                201, "Java Development"
            );

            Trainer t2 = new Trainer(
                "Priya", "priya@gmail.com", "9876543213",
                202, "Machine Learning"
            );

            // Display details
            s1.displayDetails();
            s2.displayDetails();

            t1.displayDetails();
            t2.displayDetails();

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Data: " + e.getMessage());
        }
    }
}
