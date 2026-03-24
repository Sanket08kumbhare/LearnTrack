package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import java.util.List;
import java.util.Scanner;

public class Main {


    private static final Scanner scanner = new Scanner(System.in);


    private static final StudentRepository    studentRepo    = new StudentRepository();
    private static final CourseRepository     courseRepo     = new CourseRepository();
    private static final EnrollmentRepository enrollmentRepo = new EnrollmentRepository();

    private static final StudentService    studentService    = new StudentService(studentRepo);
    private static final CourseService     courseService     = new CourseService(courseRepo);
    private static final EnrollmentService enrollmentService = new EnrollmentService(
            enrollmentRepo, studentService, courseService);

    
    public static void main(String[] args) {
        printBanner();
        seedSampleData();

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case MenuOptions.MAIN_STUDENT_MANAGEMENT:
                    studentMenu();
                    break;
                case MenuOptions.MAIN_COURSE_MANAGEMENT:
                    courseMenu();
                    break;
                case MenuOptions.MAIN_ENROLLMENT_MANAGEMENT:
                    enrollmentMenu();
                    break;
                case MenuOptions.MAIN_EXIT:
                    println("\n  Goodbye! Thank you for using " + AppConstants.APP_NAME);
                    running = false;
                    break;
                default:
                    println("  [ERROR] Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    
    private static void studentMenu() {
        boolean back = false;
        while (!back) {
            printStudentMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case MenuOptions.STUDENT_ADD:
                    addStudent();
                    break;
                case MenuOptions.STUDENT_VIEW_ALL:
                    viewAllStudents();
                    break;
                case MenuOptions.STUDENT_SEARCH_BY_ID:
                    searchStudentById();
                    break;
                case MenuOptions.STUDENT_UPDATE:
                    updateStudent();
                    break;
                case MenuOptions.STUDENT_DEACTIVATE:
                    deactivateStudent();
                    break;
                case MenuOptions.STUDENT_BACK:
                    back = true;
                    break;
                default:
                    println("  [ERROR] Invalid option.");
            }
        }
    }

    private static void addStudent() {
        println(AppConstants.LINE);
        println("  ADD NEW STUDENT");
        println(AppConstants.LINE);
        String firstName = readString("  First Name  : ");
        String lastName  = readString("  Last Name   : ");
        String email     = readString("  Email (leave blank to skip): ");
        String batch     = readString("  Batch       : ");

        try {
            Student student;
            if (email.isBlank()) {
                student = studentService.addStudent(firstName, lastName, batch);
            } else {
                student = studentService.addStudent(firstName, lastName, email, batch);
            }
            println("\n  Student added successfully!");
            println(student.toFormattedString());
        } catch (InvalidInputException e) {
            println("  [ERROR] " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        println(AppConstants.LINE);
        println("  ALL STUDENTS");
        println(AppConstants.LINE);
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            println("  No students found.");
            return;
        }
        for (Student s : students) {
            println(s.toFormattedString());
            println(AppConstants.LINE);
        }
        println("  Total: " + students.size() + " student(s)");
    }

    private static void searchStudentById() {
        int id = readInt("  Enter Student ID: ");
        try {
            Student student = studentService.findStudentById(id);
            println(AppConstants.LINE);
            println(student.toFormattedString());
        } catch (EntityNotFoundException e) {
            println("  [ERROR] " + e.getMessage());
        }
    }

    private static void updateStudent() {
        int id = readInt("  Enter Student ID to update: ");
        try {
            Student existing = studentService.findStudentById(id);
            println("  Current: " + existing.getDisplayName());
            String firstName = readString("  New First Name : ");
            String lastName  = readString("  New Last Name  : ");
            String email     = readString("  New Email (blank to keep current): ");
            String batch     = readString("  New Batch      : ");

            String emailToUse = email.isBlank() ? existing.getEmail() : email;
            studentService.updateStudent(id, firstName, lastName, emailToUse, batch);
            println("  Student updated successfully!");
        } catch (EntityNotFoundException | InvalidInputException e) {
            println("  [ERROR] " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        int id = readInt("  Enter Student ID to deactivate: ");
        try {
            studentService.deactivateStudent(id);
            println("  Student deactivated.");
        } catch (EntityNotFoundException e) {
            println("  [ERROR] " + e.getMessage());
        }
    }


    private static void courseMenu() {
        boolean back = false;
        while (!back) {
            printCourseMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case MenuOptions.COURSE_ADD:
                    addCourse();
                    break;
                case MenuOptions.COURSE_VIEW_ALL:
                    viewAllCourses();
                    break;
                case MenuOptions.COURSE_SEARCH_BY_ID:
                    searchCourseById();
                    break;
                case MenuOptions.COURSE_TOGGLE_STATUS:
                    toggleCourseStatus();
                    break;
                case MenuOptions.COURSE_BACK:
                    back = true;
                    break;
                default:
                    println("  [ERROR] Invalid option.");
            }
        }
    }

    private static void addCourse() {
        println(AppConstants.LINE);
        println("  ADD NEW COURSE");
        println(AppConstants.LINE);
        String name        = readString("  Course Name    : ");
        String description = readString("  Description    : ");
        int    weeks       = readInt("  Duration (weeks): ");

        try {
            Course course = courseService.addCourse(name, description, weeks);
            println("\n  Course added successfully!");
            println(course.toFormattedString());
        } catch (InvalidInputException e) {
            println("  [ERROR] " + e.getMessage());
        }
    }

    private static void viewAllCourses() {
        println(AppConstants.LINE);
        println("  ALL COURSES");
        println(AppConstants.LINE);
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            println("  No courses found.");
            return;
        }
        for (Course c : courses) {
            println(c.toFormattedString());
            println(AppConstants.LINE);
        }
        println("  Total: " + courses.size() + " course(s)");
    }

    private static void searchCourseById() {
        int id = readInt("  Enter Course ID: ");
        try {
            Course course = courseService.findCourseById(id);
            println(AppConstants.LINE);
            println(course.toFormattedString());
        } catch (EntityNotFoundException e) {
            println("  [ERROR] " + e.getMessage());
        }
    }

    private static void toggleCourseStatus() {
        int id = readInt("  Enter Course ID to activate/deactivate: ");
        try {
            courseService.toggleCourseStatus(id);
        } catch (EntityNotFoundException e) {
            println("  [ERROR] " + e.getMessage());
        }
    }

   
    private static void enrollmentMenu() {
        boolean back = false;
        while (!back) {
            printEnrollmentMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case MenuOptions.ENROLLMENT_ENROLL:
                    enrollStudent();
                    break;
                case MenuOptions.ENROLLMENT_VIEW_BY_STUDENT:
                    viewEnrollmentsByStudent();
                    break;
                case MenuOptions.ENROLLMENT_MARK_COMPLETED:
                    markEnrollmentCompleted();
                    break;
                case MenuOptions.ENROLLMENT_MARK_CANCELLED:
                    markEnrollmentCancelled();
                    break;
                case MenuOptions.ENROLLMENT_BACK:
                    back = true;
                    break;
                default:
                    println("  [ERROR] Invalid option.");
            }
        }
    }

    private static void enrollStudent() {
        println(AppConstants.LINE);
        println("  ENROLL STUDENT IN COURSE");
        println(AppConstants.LINE);
        int studentId = readInt("  Student ID : ");
        int courseId  = readInt("  Course ID  : ");

        try {
            Enrollment enrollment = enrollmentService.enroll(studentId, courseId);
            println("\n  Enrollment created successfully!");
            println(enrollment.toFormattedString());
        } catch (EntityNotFoundException | InvalidInputException e) {
            println("  [ERROR] " + e.getMessage());
        }
    }

    private static void viewEnrollmentsByStudent() {
        int studentId = readInt("  Enter Student ID: ");
        try {
            List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
            println(AppConstants.LINE);
            if (enrollments.isEmpty()) {
                println("  No enrollments found for Student ID " + studentId);
                return;
            }
            for (Enrollment e : enrollments) {
                println(e.toFormattedString());
                println(AppConstants.LINE);
            }
            println("  Total: " + enrollments.size() + " enrollment(s)");
        } catch (EntityNotFoundException e) {
            println("  [ERROR] " + e.getMessage());
        }
    }

    private static void markEnrollmentCompleted() {
        int enrollmentId = readInt("  Enter Enrollment ID to mark as COMPLETED: ");
        try {
            enrollmentService.markCompleted(enrollmentId);
            println("  Enrollment marked as COMPLETED.");
        } catch (EntityNotFoundException e) {
            println("  [ERROR] " + e.getMessage());
        }
    }

    private static void markEnrollmentCancelled() {
        int enrollmentId = readInt("  Enter Enrollment ID to mark as CANCELLED: ");
        try {
            enrollmentService.markCancelled(enrollmentId);
            println("  Enrollment marked as CANCELLED.");
        } catch (EntityNotFoundException e) {
            println("  [ERROR] " + e.getMessage());
        }
    }


    private static void printBanner() {
        println(AppConstants.SEPARATOR);
        println("   " + AppConstants.APP_NAME);
        println("   Version: " + AppConstants.APP_VERSION);
        println(AppConstants.SEPARATOR);
    }

    private static void printMainMenu() {
        println("\n" + AppConstants.SEPARATOR);
        println("   MAIN MENU");
        println(AppConstants.SEPARATOR);
        println("  " + MenuOptions.MAIN_STUDENT_MANAGEMENT    + ". Student Management");
        println("  " + MenuOptions.MAIN_COURSE_MANAGEMENT     + ". Course Management");
        println("  " + MenuOptions.MAIN_ENROLLMENT_MANAGEMENT + ". Enrollment Management");
        println("  " + MenuOptions.MAIN_EXIT                  + ". Exit");
        println(AppConstants.LINE);
    }

    private static void printStudentMenu() {
        println("\n" + AppConstants.SEPARATOR);
        println("   STUDENT MANAGEMENT");
        println(AppConstants.SEPARATOR);
        println("  " + MenuOptions.STUDENT_ADD          + ". Add Student");
        println("  " + MenuOptions.STUDENT_VIEW_ALL     + ". View All Students");
        println("  " + MenuOptions.STUDENT_SEARCH_BY_ID + ". Search by ID");
        println("  " + MenuOptions.STUDENT_UPDATE       + ". Update Student");
        println("  " + MenuOptions.STUDENT_DEACTIVATE   + ". Deactivate Student");
        println("  " + MenuOptions.STUDENT_BACK         + ". Back to Main Menu");
        println(AppConstants.LINE);
    }

    private static void printCourseMenu() {
        println("\n" + AppConstants.SEPARATOR);
        println("   COURSE MANAGEMENT");
        println(AppConstants.SEPARATOR);
        println("  " + MenuOptions.COURSE_ADD           + ". Add Course");
        println("  " + MenuOptions.COURSE_VIEW_ALL      + ". View All Courses");
        println("  " + MenuOptions.COURSE_SEARCH_BY_ID  + ". Search by ID");
        println("  " + MenuOptions.COURSE_TOGGLE_STATUS + ". Activate / Deactivate Course");
        println("  " + MenuOptions.COURSE_BACK          + ". Back to Main Menu");
        println(AppConstants.LINE);
    }

    private static void printEnrollmentMenu() {
        println("\n" + AppConstants.SEPARATOR);
        println("   ENROLLMENT MANAGEMENT");
        println(AppConstants.SEPARATOR);
        println("  " + MenuOptions.ENROLLMENT_ENROLL          + ". Enroll Student in Course");
        println("  " + MenuOptions.ENROLLMENT_VIEW_BY_STUDENT + ". View Enrollments by Student");
        println("  " + MenuOptions.ENROLLMENT_MARK_COMPLETED  + ". Mark Enrollment as Completed");
        println("  " + MenuOptions.ENROLLMENT_MARK_CANCELLED  + ". Mark Enrollment as Cancelled");
        println("  " + MenuOptions.ENROLLMENT_BACK            + ". Back to Main Menu");
        println(AppConstants.LINE);
    }

    
    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String line = scanner.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                println("  [ERROR] Please enter a valid number.");
            }
        }
    }

    private static void println(String text) {
        System.out.println(text);
    }

    
    private static void seedSampleData() {
        try {
            studentService.addStudent("Aarav",  "Shah",  "aaravshah@mailinator.com", "Batch-1");
            studentService.addStudent("Priya",  "Mehta", "priyaMehta@mailinator.com", "Batch-1");
            studentService.addStudent("Rohan",  "Verma", "rohanverma@mailinator.com", "Batch-2");
            studentService.addStudent("Sanket",  "Kumar", "sanketkumar@mailinator.com", "Batch-2");

            courseService.addCourse("Core Java Fundamentals", "OOP, Collections, Exceptions", 8);
            courseService.addCourse("Spring Boot Basics",     "REST APIs, Dependency Injection", 10);

            enrollmentService.enroll(1, 1);
            enrollmentService.enroll(2, 1);
            enrollmentService.enroll(3, 2);
            enrollmentService.enroll(4, 2);
            


            println("\n  [INFO] Sample data loaded: 4 students, 2 courses, 4 enrollments.");
        } catch (Exception e) {
            println("  [WARN] Sample data seed failed: " + e.getMessage());
        }
    }
}
