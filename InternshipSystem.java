import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class InternshipSystem {

    private static final int MAX_STUDENTS = 10;
    private static final int MAX_COURSES = 5;
    private static final String[] PROJECT_FIELDS = {
        "Software Development", "Artificial Intelligence", "Cybersecurity", "Data Science", "Networking"
    };

    private ArrayList<Student> students;
    private ArrayList<TrainingCenter> centers;
    private Scanner input;

    private final CenterEligibility eligibilityChecker = (kkuId, centerId) -> {
        Student student = findStudent(kkuId);
        if (student == null) {
            return "Student not found.";
        }

        TrainingCenter center = findCenter(centerId);
        if (center == null) {
            return "Training center not found.";
        }

        int score = center.calculateScore(student);
        if (score < 60) {
            return "Not eligible: matching score is " + score + "%.";
        }
        if (!center.hasSeats()) {
            return "Not eligible: no available seats.";
        }
        return "Eligible";
    };

    public InternshipSystem() {
        students = new ArrayList<>();
        centers = new ArrayList<>();
        input = new Scanner(System.in);
        initializeCenters();
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        InternshipSystem system = new InternshipSystem();
        system.run();
    }

    private void initializeCenters() {
        centers.add(new TrainingCenter(101, "Asir Software House", "Abha", "Software Development",
                new String[]{"Java Programming", "Data Structures", "Web Development", "Database Systems"}, 3));
        centers.add(new TrainingCenter(102, "Smart Vision AI Lab", "Riyadh", "Artificial Intelligence",
                new String[]{"Artificial Intelligence", "Machine Learning", "Python Programming"}, 2));
        centers.add(new TrainingCenter(103, "Secure Gate Cyber Center", "Jeddah", "Cybersecurity",
                new String[]{"Network Security", "Cryptography", "Operating Systems"}, 2));
        centers.add(new TrainingCenter(104, "DataWave Analytics", "Khamis Mushait", "Data Science",
                new String[]{"Database Systems", "Statistics", "Python Programming", "Machine Learning"}, 3));
        centers.add(new TrainingCenter(105, "NetLink Telecom", "Dammam", "Networking",
                new String[]{"Computer Networks", "Operating Systems", "Network Security"}, 2));
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = parseChoice();
            System.out.println();

            switch (choice) {
                case 1: addNewStudent(); break;
                case 2: registerCourses(); break;
                case 3: registerGraduationProject(); break;
                case 4: findMatchingTrainingCenters(); break;
                case 5: assignInternship(); break;
                case 6: searchStudent(); break;
                case 7: displayAllStudents(); break;
                case 8: adminEligibilityCheck(); break;
                case 9: listEligibleStudentsPerCenter(); break;
                case 10: exitSystem(); running = false; break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 10.");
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
        System.out.println("8. Admin Eligibility Check");
        System.out.println("9. Eligible Students per Center");
        System.out.println("10. Exit");
        System.out.print("Enter your choice: ");
    }

    private int parseChoice() {
        try {
            return Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private int parseIntInput() {
        try {
            return Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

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

    private void adminEligibilityCheck() {
        System.out.print("Enter KKU ID: ");
        String kkuId = input.nextLine().trim();

        System.out.print("Enter training center ID: ");
        int centerId = parseIntInput();

        String result = eligibilityChecker.adminCheck(kkuId, centerId);
        System.out.println(result);
    }

    private void listEligibleStudentsPerCenter() {
        System.out.print("Enter training center ID: ");
        int centerId = parseIntInput();

        TrainingCenter center = findCenter(centerId);
        if (center == null) {
            System.out.println("Training center not found.");
            return;
        }

        List<Student> eligibleStudents = new ArrayList<>();
        for (Student student : students) {
            String checkResult = eligibilityChecker.adminCheck(student.getKkuId(), centerId);
            if (checkResult.startsWith("Eligible")) {
                eligibleStudents.add(student);
            }
        }

        if (eligibleStudents.isEmpty()) {
            System.out.println("No eligible students for " + center.getName() + ".");
            return;
        }

        eligibleStudents.sort((s1, s2) -> Integer.compare(center.calculateScore(s2), center.calculateScore(s1)));

        System.out.println("ELIGIBLE STUDENTS: " + center.getName());
        System.out.printf("%-14s%-24s%s%n", "KKU ID", "Name", "Score");
        for (Student s : eligibleStudents) {
            System.out.printf("%-14s%-24s%d%%%n", s.getKkuId(), s.getName(), center.calculateScore(s));
        }
    }

    private void exitSystem() {
        System.out.println("Thank you for using the BSc Internship Matching System.");
        System.out.println("Goodbye!");
    }

    public Student findStudent(String id) {
        for (Student s : students) {
            if (s.getKkuId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    public TrainingCenter findCenter(int centerId) {
        for (TrainingCenter center : centers) {
            if (center.getCenterId() == centerId) {
                return center;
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
