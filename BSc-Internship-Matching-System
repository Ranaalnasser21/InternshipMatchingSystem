/**
 * Project: BSc Internship Matching System (KKU)
 * 
 * Team Contributions:
 * - Part Rana  : Student Models & Options 1, 2, 3
 * - Part Lama  : Matching Architecture & Options 4, 5
 * - Part Dania : Main System Controller & Options 6, 7, 8
 */

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

// Part Lama: Matchable Interface
interface Matchable {
    int calculateScore(Student student);
}

// Part Rana: Abstract Person Class
abstract class Person {
    private String name;
    private String kkuId;

    public Person(String name, String kkuId) {
        this.name = name;
        this.kkuId = kkuId;
    }

    public String getName() {
        return name;
    }

    public String getKkuId() {
        return kkuId;
    }

    public abstract void display();
}

// Part Rana: Student Class
class Student extends Person {
    private String major;
    private ArrayList<String> courses;
    private String projectTitle;
    private String projectField;
    private TrainingCenter internship;

    public Student(String name, String kkuId, String major) {
        super(name, kkuId);
        this.major = major;
        this.courses = new ArrayList<>();
        this.projectTitle = null;
        this.projectField = null;
        this.internship = null;
    }

    public void addCourse(String course) {
        courses.add(course);
    }

    public boolean hasCourse(String course) {
        for (String c : courses) {
            if (c.equalsIgnoreCase(course)) {
                return true;
            }
        }
        return false;
    }

    public void setProject(String title, String field) {
        this.projectTitle = title;
        this.projectField = field;
    }

    public boolean hasProject() {
        return projectTitle != null && !projectTitle.isEmpty()
                && projectField != null && !projectField.isEmpty();
    }

    public void setInternship(TrainingCenter center) {
        this.internship = center;
    }

    public String getMajor() {
        return major;
    }

    public ArrayList<String> getCourses() {
        return new ArrayList<>(courses);
    }

    public int getCourseCount() {
        return courses.size();
    }

    public String getProjectTitle() {
        return projectTitle;
    }

    public String getProjectField() {
        return projectField;
    }

    public TrainingCenter getInternship() {
        return internship;
    }

    @Override
    public void display() {
        System.out.println("Name: " + getName());
        System.out.println("Major: " + major);
        System.out.println("Courses: " + (courses.isEmpty() ? "None" : String.join(", ", courses)));
        System.out.println("Project: " + (hasProject() ? projectTitle + " (" + projectField + ")" : "Not registered"));
        System.out.println("Internship: " + (internship != null ? internship.getName() + " - " + internship.getCity() : "Not assigned"));
    }
}

// Part Lama: TrainingCenter Class
class TrainingCenter implements Matchable {
    private String name;
    private String city;
    private String field;
    private String[] relatedCourses;
    private int seats;

    public TrainingCenter(String name, String city, String field, String[] relatedCourses, int seats) {
        this.name = name;
        this.city = city;
        this.field = field;
        this.relatedCourses = relatedCourses.clone();
        this.seats = seats;
    }

    @Override
    public int calculateScore(Student student) {
        int score = 0;
        if (student.hasProject() && field.equalsIgnoreCase(student.getProjectField())) {
            score += 60;
        }

        int courseScore = 0;
        for (String course : relatedCourses) {
            if (student.hasCourse(course)) {
                courseScore += 20;
            }
        }
        score += Math.min(courseScore, 40);
        return score;
    }

    public boolean hasSeats() {
        return seats > 0;
    }

    public void takeSeat() {
        if (seats > 0) {
            seats--;
        }
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getField() {
        return field;
    }

    public String[] getRelatedCourses() {
        return relatedCourses.clone();
    }

    public int getSeats() {
        return seats;
    }
}

// Part Dania: System Controller
public class InternshipSystem {

    private static final int MAX_STUDENTS = 10;
    private static final int MAX_COURSES = 5;
    private static final String[] PROJECT_FIELDS = {
        "Software Development", "Artificial Intelligence", "Cybersecurity", "Data Science", "Networking"
    };

    private ArrayList<Student> students;
    private ArrayList<TrainingCenter> centers;
    private Scanner input;

    public InternshipSystem() {
        students = new ArrayList<>();
        centers = new ArrayList<>();
        input = new Scanner(System.in);
        initializeCenters();
    }

    public static void main(String[] args) {
        InternshipSystem system = new InternshipSystem();
        system.run();
    }

    private void initializeCenters() {
        centers.add(new TrainingCenter("Asir Software House", "Abha", "Software Development",
                new String[]{"Java Programming", "Data Structures", "Web Development", "Database Systems"}, 3));
        centers.add(new TrainingCenter("Smart Vision AI Lab", "Riyadh", "Artificial Intelligence",
                new String[]{"Artificial Intelligence", "Machine Learning", "Python Programming"}, 2));
        centers.add(new TrainingCenter("Secure Gate Cyber Center", "Jeddah", "Cybersecurity",
                new String[]{"Network Security", "Cryptography", "Operating Systems"}, 2));
        centers.add(new TrainingCenter("DataWave Analytics", "Khamis Mushait", "Data Science",
                new String[]{"Database Systems", "Statistics", "Python Programming", "Machine Learning"}, 3));
        centers.add(new TrainingCenter("NetLink Telecom", "Dammam", "Networking",
                new String[]{"Computer Networks", "Operating Systems", "Network Security"}, 2));
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = parseChoice();
            System.out.println();

            switch (choice) {
                case 1: addNewStudent(); break;               // Part Rana
                case 2: registerCourses(); break;             // Part Rana
                case 3: registerGraduationProject(); break;   // Part Rana
                case 4: findMatchingTrainingCenters(); break; // Part Lama
                case 5: assignInternship(); break;            // Part Lama
                case 6: searchStudent(); break;               // Part Dania
                case 7: displayAllStudents(); break;          // Part Dania
                case 8: exitSystem(); running = false; break; // Part Dania
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 8.");
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("1. Add New Student");
        System.out.println("2. Register Courses");
        System.out.println("3. Register Graduation Project");
        System.out.println("4. Find Matching Training Centers");
        System.out.println("5. Assign Internship");
        System.out.println("6. Search Student");
        System.out.println("7. Display All Students");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }

    private int parseChoice() {
        try {
            return Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Part Rana: Options 1, 2, 3 Implementation
    private void addNewStudent() {
        if (students.size() >= MAX_STUDENTS) {
            System.out.println("The system has reached the maximum number of students. Cannot add a new student.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = toTitleCase(input.nextLine());
        if (name.length() < 2) {
            System.out.println("Invalid name. The name must contain at least 2 characters.");
            return;
        }

        System.out.print("Enter KKU ID: ");
        String id = input.nextLine().trim();
        if (!id.matches("4\\d{8}")) {
            System.out.println("Invalid KKU ID. The ID must contain 9 digits and start with 4.");
            return;
        }
        if (findStudent(id) != null) {
            System.out.println("This KKU ID is already registered.");
            return;
        }

        System.out.print("Enter major: ");
        String major = toTitleCase(input.nextLine());
        if (major.isEmpty()) {
            System.out.println("Invalid major. The major must not be empty.");
            return;
        }

        students.add(new Student(name, id, major));
        System.out.println("Student added successfully.");
    }

    private void registerCourses() {
        Student student = promptAndFindStudent();
        if (student == null) return;

        System.out.print("Enter number of courses: ");
        int count = parseChoice();

        if (count < 1 || count > MAX_COURSES || (student.getCourseCount() + count) > MAX_COURSES) {
            System.out.println("Invalid number of courses. A student can register between 1 and 5 courses.");
            return;
        }

        int added = 0;
        while (added < count) {
            System.out.print("Enter course " + (added + 1) + ": ");
            String course = input.nextLine().trim().replaceAll("\\s+", " ");
            if (course.isEmpty()) {
                System.out.println("Course name must not be empty.");
            } else if (student.hasCourse(course)) {
                System.out.println("Course already registered.");
            } else {
                student.addCourse(course);
                added++;
            }
        }
        System.out.println("Courses registered successfully.");
    }

    private void registerGraduationProject() {
        Student student = promptAndFindStudent();
        if (student == null) return;

        System.out.print("Enter project title: ");
        String title = input.nextLine().trim().replaceAll("\\s+", " ");
        if (title.isEmpty()) {
            System.out.println("Project title must not be empty.");
            return;
        }

        System.out.println("Select project field:");
        for (int i = 0; i < PROJECT_FIELDS.length; i++) {
            System.out.println((i + 1) + ". " + PROJECT_FIELDS[i]);
        }
        System.out.print("Enter field number: ");

        int fieldChoice = parseChoice();
        if (fieldChoice < 1 || fieldChoice > PROJECT_FIELDS.length) {
            System.out.println("Invalid field. Please choose a number between 1 and 5.");
            return;
        }

        student.setProject(title, PROJECT_FIELDS[fieldChoice - 1]);
        System.out.println("Graduation project registered successfully.");
    }

    // Part Lama: Options 4, 5 Implementation
    private void findMatchingTrainingCenters() {
        Student student = promptAndFindStudent();
        if (student == null || !isReadyForMatching(student)) return;

        System.out.println("==================== MATCHING TRAINING CENTERS ====================");
        System.out.printf("%-26s%-16s%-24s%s%n", "Center", "City", "Field", "Score");
        System.out.println("-------------------------------------------------------------------");

        for (TrainingCenter center : centers) {
            System.out.printf("%-26s%-16s%-24s%d%%%n",
                    center.getName(), center.getCity(), center.getField(), center.calculateScore(student));
        }
        System.out.println("-------------------------------------------------------------------");

        TrainingCenter best = getBestMatch(student);
        System.out.println("Best Match: " + best.getName() + " (" + best.calculateScore(student) + "%)");
    }

    private void assignInternship() {
        Student student = promptAndFindStudent();
        if (student == null || !isReadyForMatching(student)) return;

        if (student.getInternship() != null) {
            System.out.println("This student is already assigned to " + student.getInternship().getName() + ".");
            return;
        }

        TrainingCenter bestAvailable = null;
        int bestScore = -1;
        for (TrainingCenter center : centers) {
            if (center.hasSeats() && center.calculateScore(student) > bestScore) {
                bestScore = center.calculateScore(student);
                bestAvailable = center;
            }
        }

        if (bestAvailable == null) {
            System.out.println("No training center with free seats is available.");
            return;
        }

        bestAvailable.takeSeat();
        student.setInternship(bestAvailable);
        System.out.println("Internship assigned successfully.");
        System.out.println("Center: " + bestAvailable.getName());
        System.out.println("City: " + bestAvailable.getCity());
        System.out.println("Score: " + bestScore + "%");
    }

    // Part Dania: Options 6, 7, 8 Implementation
    private void searchStudent() {
        Student student = promptAndFindStudent();
        if (student == null) return;

        System.out.println("Student Found!");
        student.display();
    }

    private void displayAllStudents() {
        System.out.println("============================== ALL STUDENTS ==============================");
        System.out.printf("%-22s%-12s%-24s%s%n", "Name", "KKU ID", "Major", "Internship");
        System.out.println("--------------------------------------------------------------------------");

        int assignedCount = 0;
        for (Student s : students) {
            String status = "Not assigned";
            if (s.getInternship() != null) {
                status = s.getInternship().getName();
                assignedCount++;
            }
            System.out.printf("%-22s%-12s%-24s%s%n", s.getName(), s.getKkuId(), s.getMajor(), status);
        }

        if (students.isEmpty()) {
            System.out.println("No students have been added yet.");
        }

        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Number of students: " + students.size());
        System.out.println("Assigned: " + assignedCount);
        System.out.println("Not assigned: " + (students.size() - assignedCount));
    }

    private void exitSystem() {
        System.out.println("Thank you for using the BSc Internship Matching System.");
        System.out.println("Goodbye!");
    }

    // Helper Methods
    public Student findStudent(String id) {
        for (Student s : students) {
            if (s.getKkuId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    public TrainingCenter getBestMatch(Student student) {
        TrainingCenter best = null;
        int bestScore = -1;
        for (TrainingCenter center : centers) {
            int score = center.calculateScore(student);
            if (score > bestScore) {
                bestScore = score;
                best = center;
            }
        }
        return best;
    }

    private Student promptAndFindStudent() {
        System.out.print("Enter KKU ID: ");
        String id = input.nextLine().trim();
        if (!id.matches("4\\d{8}")) {
            System.out.println("Invalid KKU ID. The ID must contain 9 digits and start with 4.");
            return null;
        }
        Student student = findStudent(id);
        if (student == null) {
            System.out.println("Student not found.");
        }
        return student;
    }

    private boolean isReadyForMatching(Student student) {
        if (student.getCourseCount() == 0) {
            System.out.println("No courses have been registered for this student. Please register courses first.");
            return false;
        }
        if (!student.hasProject()) {
            System.out.println("No graduation project has been registered for this student. Please register the graduation project first.");
            return false;
        }
        return true;
    }

    private String toTitleCase(String text) {
        String clean = text.trim().replaceAll("\\s+", " ");
        if (clean.isEmpty()) return clean;

        String[] words = clean.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            sb.append(words[i].substring(0, 1).toUpperCase(Locale.ROOT))
              .append(words[i].substring(1).toLowerCase(Locale.ROOT));
            if (i < words.length - 1) sb.append(" ");
        }
        return sb.toString();
    }
}
