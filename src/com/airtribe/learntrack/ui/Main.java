package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.*;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;
import java.util.Scanner;


public class Main {

    private static final StudentService    studentService    = new StudentService();
    private static final CourseService     courseService     = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println(" ");
        System.out.println("    Welcome to LearnTrack    ");
        System.out.println(" ");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter choice");
            switch (choice) {
                case 1  -> studentMenu();
                case 2  -> courseMenu();
                case 3  -> enrollmentMenu();
                case 0  -> { running = false; System.out.println("Goodbye!"); }
                default -> System.out.println(" Invalid option. Please try again.\n");
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n── Main Menu ──────────────────");
        System.out.println("  1. Student Management");
        System.out.println("  2. Course Management");
        System.out.println("  3. Enrollment Management");
        System.out.println("  0. Exit");
        System.out.println("───────────────────────────────");
    }


    private static void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n── Student Management ─────────");
            System.out.println("  1. Add student (with email)");
            System.out.println("  2. Add student (no email)");
            System.out.println("  3. View all students");
            System.out.println("  4. Search student by ID");
            System.out.println("  5. Update student name / batch");
            System.out.println("  6. Deactivate student");
            System.out.println("  0. Back");
            System.out.println("───────────────────────────────");

            int choice = readInt("Enter choice");
            switch (choice) {
                case 1  -> addStudentWithEmail();
                case 2  -> addStudentWithoutEmail();
                case 3  -> listAllStudents();
                case 4  -> searchStudentById();
                case 5  -> updateStudent();
                case 6  -> deactivateStudent();
                case 0  -> back = true;
                default -> System.out.println("  [!] Invalid option.\n");
            }
        }
    }

    private static void addStudentWithEmail() {
        try {
            String firstName = readString("First name");
            String lastName  = readString("Last name");
            String email     = readString("Email");
            String batch     = readString("Batch (e.g. Jan-2025)");
            Student s = studentService.addStudent(firstName, lastName, email, batch);
            System.out.println("  [✓] Student added: " + s);
        } catch (InvalidInputException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    private static void addStudentWithoutEmail() {
        try {
            String firstName = readString("First name");
            String lastName  = readString("Last name");
            String batch     = readString("Batch (e.g. Jan-2025)");
            Student s = studentService.addStudent(firstName, lastName, batch);
            System.out.println("  [✓] Student added: " + s);
        } catch (InvalidInputException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    private static void listAllStudents() {
        List<Student> all = studentService.listAllStudents();
        if (all.isEmpty()) {
            System.out.println("  No students found.");
            return;
        }
        System.out.println("\n  -- All Students --");
        for (Student s : all) System.out.println("  " + s);
    }

    private static void searchStudentById() {
        try {
            int id = readInt("Student ID");
            Student s = studentService.findStudentById(id);
            System.out.println("  Found: " + s);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    private static void updateStudent() {
        try {
            int    id        = readInt("Student ID");
            String firstName = readString("New first name");
            String lastName  = readString("New last name");
            String batch     = readString("New batch (or press Enter to keep same)");
            if (batch.isBlank()) {
                studentService.updateStudent(id, firstName, lastName);
            } else {
                studentService.updateStudent(id, firstName, lastName, batch);
            }
            System.out.println("   Student updated: " + studentService.findStudentById(id));
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("   " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        try {
            int id = readInt("Student ID to deactivate");
            studentService.deactivateStudent(id);
            System.out.println("Student ID " + id + " deactivated.");
        } catch (EntityNotFoundException e) {
            System.out.println( e.getMessage());
        }
    }

    private static void courseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n── Course Management ──────────");
            System.out.println("  1. Add course");
            System.out.println("  2. View all courses");
            System.out.println("  3. Search course by ID");
            System.out.println("  4. Update course");
            System.out.println("  5. Toggle course active/inactive");
            System.out.println("  0. Back");
            System.out.println("───────────────────────────────");

            int choice = readInt("Enter choice");
            switch (choice) {
                case 1  -> addCourse();
                case 2  -> listAllCourses();
                case 3  -> searchCourseById();
                case 4  -> updateCourse();
                case 5  -> toggleCourse();
                case 0  -> back = true;
                default -> System.out.println("  [!] Invalid option.\n");
            }
        }
    }

    private static void addCourse() {
        try {
            String courseName   = readString("Course name");
            String description  = readString("Description");
            int    weeks        = readInt("Duration (weeks)");
            Course c = courseService.addCourse(courseName, description, weeks);
            System.out.println("Course added: " + c);
        } catch (InvalidInputException e) {
            System.out.println( e.getMessage());
        }
    }

    private static void listAllCourses() {
        List<Course> all = courseService.listAllCourses();
        if (all.isEmpty()) { System.out.println("  No courses found."); return; }
        System.out.println("\n  -- All Courses --");
        for (Course c : all) System.out.println("  " + c);
    }

    private static void searchCourseById() {
        try {
            int id = readInt("Course ID");
            System.out.println("  Found: " + courseService.findCourseById(id));
        } catch (EntityNotFoundException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    private static void updateCourse() {
        try {
            int    id    = readInt("Course ID");
            String name  = readString("New course name");
            String desc  = readString("New description");
            courseService.updateCourse(id, name, desc);
            System.out.println("Course updated: " + courseService.findCourseById(id));
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println( e.getMessage());
        }
    }

    private static void toggleCourse() {
        try {
            int id = readInt("Course ID");
            courseService.toggleCourseStatus(id);
            Course c = courseService.findCourseById(id);
            System.out.println("Course '" + c.getCourseName() + "' is now " + (c.isActive() ? "ACTIVE" : "INACTIVE"));
        } catch (EntityNotFoundException e) {
            System.out.println( e.getMessage());
        }
    }

    // ════════════════════════════════════════════════════════════════════════
    //  ENROLLMENT MENU
    // ════════════════════════════════════════════════════════════════════════
    private static void enrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n── Enrollment Management ──────");
            System.out.println("  1. Enroll student in course");
            System.out.println("  2. View enrollments by student");
            System.out.println("  3. View enrollments by course");
            System.out.println("  4. View all enrollments");
            System.out.println("  5. Mark enrollment as COMPLETED");
            System.out.println("  6. Cancel enrollment");
            System.out.println("  0. Back");
            System.out.println("───────────────────────────────");

            int choice = readInt("Enter choice");
            switch (choice) {
                case 1  -> enrollStudent();
                case 2  -> viewEnrollmentsByStudent();
                case 3  -> viewEnrollmentsByCourse();
                case 4  -> viewAllEnrollments();
                case 5  -> completeEnrollment();
                case 6  -> cancelEnrollment();
                case 0  -> back = true;
                default -> System.out.println("  [!] Invalid option.\n");
            }
        }
    }

    private static void enrollStudent() {
        try {
            int    studentId = readInt("Student ID");
            int    courseId  = readInt("Course ID");
            String date      = readString("Enrollment date (e.g. 2025-01-15)");
            Enrollment e = enrollmentService.enroll(studentId, courseId, date);
            System.out.println("Enrolled: " + e);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void viewEnrollmentsByStudent() {
        try {
            int              id   = readInt("Student ID");
            List<Enrollment> list = enrollmentService.getEnrollmentsByStudent(id);
            printEnrollments(list);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void viewEnrollmentsByCourse() {
        try {
            int id   = readInt("Course ID");
            List<Enrollment> list = enrollmentService.getEnrollmentsByCourse(id);
            printEnrollments(list);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void viewAllEnrollments() {
        printEnrollments(enrollmentService.listAllEnrollments());
    }

    private static void completeEnrollment() {
        try {
            int id = readInt("Enrollment ID");
            enrollmentService.completeEnrollment(id);
            System.out.println("Enrollment ID " + id + " marked as COMPLETED.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void cancelEnrollment() {
        try {
            int id = readInt("Enrollment ID");
            enrollmentService.cancelEnrollment(id);
            System.out.println("nrollment ID " + id + " CANCELLED.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printEnrollments(List<Enrollment> list) {
        if (list.isEmpty()) { System.out.println("  No enrollments found."); return; }
        for (Enrollment e : list) System.out.println("  " + e);
    }

    /** Reads a trimmed, non-blank string from the user. */
    private static String readString(String prompt) {
        System.out.print("  " + prompt + ": ");
        return scanner.nextLine();
    }


    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print("  " + prompt + ": ");
                String line = scanner.nextLine();
                return InputValidator.parseIntSafe(line, prompt);
            } catch (InvalidInputException e) {
                System.out.println( e.getMessage() + " Please enter a number.");
            }
        }
    }
}
