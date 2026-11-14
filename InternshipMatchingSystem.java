import java.util.ArrayList;
import java.util.Scanner;

// Student class: Represents a single student object (OOP concept)
class Student {
    private String id;
    private String name;
    private ArrayList<String> courses;

    // Constructor to initialize student data
    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new ArrayList<>();
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }

    // Method to add a course
    public void addCourse(String course) {
        courses.add(course);
    }

    // Method to display student info
    public void display() {
        System.out.println("ID: " + id + " | Name: " + name);
        System.out.println("Courses: " + courses);
    }
}

public class InternshipMatchingSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>(); // To store all students dynamically
        int choice;

        do {
            // Display Menu
            System.out.println("\n--- Internship Matching System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course to Student");
            System.out.println("3. Display All Students");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            
            choice = input.nextInt();
            input.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    // Logic: Get data and create a new Student object
                    System.out.print("Enter ID: ");
                    String studentId = input.nextLine();
                    System.out.print("Enter Name: ");
                    String studentName = input.nextLine();
                    
                    students.add(new Student(studentId, studentName));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    // Logic: Search for student by ID first, then add course
                    System.out.print("Enter Student ID: ");
                    String searchId = input.nextLine();
                    Student target = null;

                    for (Student s : students) {
                        if (s.getId().equals(searchId)) {
                            target = s;
                            break;
                        }
                    }

                    if (target != null) {
                        System.out.print("Enter Course Name: ");
                        String courseName = input.nextLine();
                        target.addCourse(courseName);
                        System.out.println("Course added!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 3:
                    // Logic: Loop through the list and print each student
                    System.out.println("\n--- Student List ---");
                    if (students.isEmpty()) {
                        System.out.println("No students yet.");
                    } else {
                        for (Student s : students) {
                            s.display();
                            System.out.println("----------------");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        input.close();
    }
}
