package sms.ui;

import sms.model.Faculty;
import sms.model.Student;
import sms.model.Subject;
import sms.repository.*;
import sms.service.*;

import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {

    private final StudentService studentService;
    private final FacultyService facultyService;
    private final SubjectService subjectService;
    private final ReportService  reportService;
    private final Scanner        sc;

    public ConsoleMenu() {
        StudentRepository studentRepo  = new StudentRepository();
        FacultyRepository facultyRepo  = new FacultyRepository();
        SubjectRepository subjectRepo  = new SubjectRepository();

        this.studentService = new StudentService(studentRepo);
        this.facultyService = new FacultyService(facultyRepo);
        this.subjectService = new SubjectService(subjectRepo);
        this.reportService  = new ReportService(studentService);
        this.sc             = new Scanner(System.in);
    }

    public void start() {
        printBanner();
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter choice");
            switch (choice) {
                case 1  -> studentMenu();
                case 2  -> facultyMenu();
                case 3  -> subjectMenu();
                case 4  -> reportsMenu();
                case 0  -> { System.out.println("\n  Goodbye!\n"); running = false; }
                default -> System.out.println("  Invalid option.\n");
            }
        }
        sc.close();
    }

    // ─── Student Sub-menu ──────────────────────────────────────────────────────

    private void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n┌─ STUDENT MANAGEMENT ─────────────────┐");
            System.out.println("│  1. Enroll new student                │");
            System.out.println("│  2. View student by ID                │");
            System.out.println("│  3. List all students                 │");
            System.out.println("│  4. Update attendance                 │");
            System.out.println("│  5. Add result/marks                  │");
            System.out.println("│  6. Delete student                    │");
            System.out.println("│  0. Back                              │");
            System.out.println("└───────────────────────────────────────┘");

            switch (readInt("Choice")) {
                case 1 -> enrollStudent();
                case 2 -> viewStudent();
                case 3 -> reportService.printAllStudents();
                case 4 -> updateAttendance();
                case 5 -> addResult();
                case 6 -> deleteStudent();
                case 0 -> back = true;
                default -> System.out.println("  Invalid option.");
            }
        }
    }

    private void enrollStudent() {
        System.out.println("\n  -- Enroll New Student --");
        String name   = readString("Name");
        String email  = readString("Email");
        String phone  = readString("Phone (10-digit)");
        String branch = readString("Branch (e.g. CSE, ECE)");
        int    sem    = readInt("Current Semester (1-8)");

        try {
            Student s = studentService.enroll(name, email, phone, branch, sem);
            System.out.println("  ✔ Student enrolled. ID: " + s.getId());
        } catch (Exception e) {
            System.out.println("  ✘ Error: " + e.getMessage());
        }
    }

    private void viewStudent() {
        String id = readString("Student ID");
        try {
            reportService.printStudentReport(id);
        } catch (Exception e) {
            System.out.println("  ✘ " + e.getMessage());
        }
    }

    private void updateAttendance() {
        String id         = readString("Student ID");
        double attendance = readDouble("Attendance % (0-100)");
        try {
            studentService.updateAttendance(id, attendance);
            System.out.println("  ✔ Attendance updated.");
        } catch (Exception e) {
            System.out.println("  ✘ Error: " + e.getMessage());
        }
    }

    private void addResult() {
        String subjectCode = readString("Subject Code");
        try {
            Subject subject    = subjectService.findByCode(subjectCode);
            String  studentId  = readString("Student ID");
            double  score      = readDouble("Score (0-100)");
            int     semester   = readInt("Semester");
            studentService.addResult(studentId, subject, score, semester);
            System.out.println("  ✔ Result added.");
        } catch (Exception e) {
            System.out.println("  ✘ Error: " + e.getMessage());
        }
    }

    private void deleteStudent() {
        String id = readString("Student ID to delete");
        try {
            studentService.delete(id);
            System.out.println("  ✔ Student removed.");
        } catch (Exception e) {
            System.out.println("  ✘ " + e.getMessage());
        }
    }

    // ─── Faculty Sub-menu ──────────────────────────────────────────────────────

    private void facultyMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n┌─ FACULTY MANAGEMENT ─────────────────┐");
            System.out.println("│  1. Add faculty member                │");
            System.out.println("│  2. View faculty by ID                │");
            System.out.println("│  3. List all faculty                  │");
            System.out.println("│  4. Assign subject to faculty         │");
            System.out.println("│  5. Delete faculty                    │");
            System.out.println("│  0. Back                              │");
            System.out.println("└───────────────────────────────────────┘");

            switch (readInt("Choice")) {
                case 1 -> addFaculty();
                case 2 -> viewFaculty();
                case 3 -> listFaculty();
                case 4 -> assignSubjectToFaculty();
                case 5 -> deleteFaculty();
                case 0 -> back = true;
                default -> System.out.println("  Invalid option.");
            }
        }
    }

    private void addFaculty() {
        System.out.println("\n  -- Add Faculty --");
        String name        = readString("Name");
        String email       = readString("Email");
        String phone       = readString("Phone (10-digit)");
        String department  = readString("Department");
        String designation = readString("Designation");

        try {
            Faculty f = facultyService.addFaculty(name, email, phone, department, designation);
            System.out.println("  ✔ Faculty added. ID: " + f.getId());
        } catch (Exception e) {
            System.out.println("  ✘ Error: " + e.getMessage());
        }
    }

    private void viewFaculty() {
        String id = readString("Faculty ID");
        try {
            Faculty f = facultyService.findById(id);
            System.out.println("\n  " + f);
            System.out.println("  Assigned Subjects:");
            if (f.getAssignedSubjects().isEmpty()) {
                System.out.println("    (none)");
            } else {
                f.getAssignedSubjects().forEach(s -> System.out.println("    - " + s));
            }
        } catch (Exception e) {
            System.out.println("  ✘ " + e.getMessage());
        }
    }

    private void listFaculty() {
        List<Faculty> all = facultyService.findAll();
        System.out.println("\n  -- Faculty List --");
        if (all.isEmpty()) System.out.println("  (no faculty records)");
        else all.forEach(f -> System.out.println("  " + f));
        System.out.println();
    }

    private void assignSubjectToFaculty() {
        String facultyId   = readString("Faculty ID");
        String subjectCode = readString("Subject Code");
        try {
            Subject subject = subjectService.findByCode(subjectCode);
            facultyService.assignSubject(facultyId, subject);
            System.out.println("  ✔ Subject assigned.");
        } catch (Exception e) {
            System.out.println("  ✘ Error: " + e.getMessage());
        }
    }

    private void deleteFaculty() {
        String id = readString("Faculty ID to delete");
        try {
            facultyService.delete(id);
            System.out.println("  ✔ Faculty removed.");
        } catch (Exception e) {
            System.out.println("  ✘ " + e.getMessage());
        }
    }

    // ─── Subject Sub-menu ──────────────────────────────────────────────────────

    private void subjectMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n┌─ SUBJECT MANAGEMENT ─────────────────┐");
            System.out.println("│  1. Add subject                       │");
            System.out.println("│  2. List all subjects                 │");
            System.out.println("│  0. Back                              │");
            System.out.println("└───────────────────────────────────────┘");

            switch (readInt("Choice")) {
                case 1 -> addSubject();
                case 2 -> listSubjects();
                case 0 -> back = true;
                default -> System.out.println("  Invalid option.");
            }
        }
    }

    private void addSubject() {
        System.out.println("\n  -- Add Subject --");
        String prefix  = readString("Subject Code Prefix (e.g. CS, EC, ME)");
        String name    = readString("Subject Name");
        int    credits = readInt("Credits (1-6)");
        try {
            Subject s = subjectService.addSubject(prefix, name, credits);
            System.out.println("  ✔ Subject added. Code: " + s.getSubjectCode());
        } catch (Exception e) {
            System.out.println("  ✘ Error: " + e.getMessage());
        }
    }

    private void listSubjects() {
        List<Subject> all = subjectService.findAll();
        System.out.println("\n  -- Subject List --");
        if (all.isEmpty()) System.out.println("  (no subjects added)");
        else all.forEach(s -> System.out.println("  " + s));
        System.out.println();
    }

    // ─── Reports Sub-menu ─────────────────────────────────────────────────────

    private void reportsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n┌─ REPORTS ─────────────────────────────┐");
            System.out.println("│  1. Student academic report            │");
            System.out.println("│  2. Merit list (top N students)        │");
            System.out.println("│  3. Attendance defaulters              │");
            System.out.println("│  0. Back                               │");
            System.out.println("└────────────────────────────────────────┘");

            switch (readInt("Choice")) {
                case 1 -> { String id = readString("Student ID"); reportService.printStudentReport(id); }
                case 2 -> { int n = readInt("Top N");             reportService.printMeritList(n); }
                case 3 -> { double t = readDouble("Threshold %"); reportService.printAttendanceDefaulters(t); }
                case 0 -> back = true;
                default -> System.out.println("  Invalid option.");
            }
        }
    }

    // ─── Helpers ──────────────────────────────────────────────────────────────

    private void printBanner() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║       STUDENT MANAGEMENT SYSTEM — COLLEGE        ║");
        System.out.println("║              Java OOP Project  v1.0              ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();
    }

    private void printMainMenu() {
        System.out.println("┌─ MAIN MENU ──────────────────────────────┐");
        System.out.println("│  1. Student Management                    │");
        System.out.println("│  2. Faculty Management                    │");
        System.out.println("│  3. Subject Management                    │");
        System.out.println("│  4. Reports                               │");
        System.out.println("│  0. Exit                                  │");
        System.out.println("└───────────────────────────────────────────┘");
    }

    private String readString(String prompt) {
        System.out.print("  " + prompt + ": ");
        return sc.nextLine().trim();
    }

    private int readInt(String prompt) {
        System.out.print("  " + prompt + ": ");
        try {
            int val = Integer.parseInt(sc.nextLine().trim());
            return val;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private double readDouble(String prompt) {
        System.out.print("  " + prompt + ": ");
        try {
            return Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
