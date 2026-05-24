package sms.service;

import sms.model.Result;
import sms.model.Student;
import sms.util.TablePrinter;

import java.util.List;

// Generates formatted academic and attendance reports
public class ReportService {

    private final StudentService studentService;

    public ReportService(StudentService studentService) {
        this.studentService = studentService;
    }

    public void printStudentReport(String studentId) {
        Student s = studentService.findById(studentId);
        int width = 75;

        TablePrinter.printHeader("STUDENT ACADEMIC REPORT", width);
        System.out.printf("  ID       : %s%n", s.getId());
        System.out.printf("  Name     : %s%n", s.getName());
        System.out.printf("  Branch   : %s%n", s.getBranch());
        System.out.printf("  Semester : %d%n", s.getCurrentSemester());
        System.out.printf("  Email    : %s%n", s.getEmail());
        System.out.printf("  Phone    : %s%n", s.getPhone());
        System.out.printf("  Attendance: %.1f%%%n", s.getAttendancePercent());
        TablePrinter.printDivider(width);

        if (s.getResults().isEmpty()) {
            TablePrinter.printEmptyMessage("No results recorded yet.");
        } else {
            System.out.println("  RESULTS:");
            for (Result r : s.getResults()) {
                System.out.println("    " + r);
            }
            TablePrinter.printDivider(width);
            System.out.printf("  CGPA: %.2f / 10.00%n", s.calculateCGPA());
        }
        TablePrinter.printDivider(width);
        System.out.println();
    }

    public void printMeritList(int topN) {
        List<Student> top = studentService.getTopStudents(topN);
        int width = 65;

        TablePrinter.printHeader("MERIT LIST — TOP " + topN + " STUDENTS", width);
        int rank = 1;
        for (Student s : top) {
            System.out.printf("  #%d  %-12s %-25s CGPA: %.2f  Attendance: %.1f%%%n",
                    rank++, s.getId(), s.getName(),
                    s.calculateCGPA(), s.getAttendancePercent());
        }
        TablePrinter.printDivider(width);
        System.out.println();
    }

    public void printAttendanceDefaulters(double threshold) {
        List<Student> defaulters = studentService.getAttendanceDefaulters(threshold);
        int width = 65;

        TablePrinter.printHeader("ATTENDANCE DEFAULTERS (< " + threshold + "%)", width);
        if (defaulters.isEmpty()) {
            TablePrinter.printEmptyMessage("All students are above the threshold.");
        } else {
            for (Student s : defaulters) {
                System.out.printf("  %-12s %-25s %.1f%%%n",
                        s.getId(), s.getName(), s.getAttendancePercent());
            }
        }
        TablePrinter.printDivider(width);
        System.out.println();
    }

    public void printAllStudents() {
        List<Student> all = studentService.findAll();
        int width = 90;

        TablePrinter.printHeader("ALL ENROLLED STUDENTS", width);
        if (all.isEmpty()) {
            TablePrinter.printEmptyMessage("No students enrolled.");
        } else {
            for (Student s : all) {
                System.out.println("  " + s);
            }
        }
        TablePrinter.printDivider(width);
        System.out.println();
    }
}
