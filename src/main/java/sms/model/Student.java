package sms.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student extends Person {

    private String       branch;
    private int          currentSemester;
    private double       attendancePercent;
    private List<Result> results;

    public Student(String id, String name, String email, String phone,
                   String branch, int currentSemester) {
        super(id, name, email, phone);
        this.branch            = branch;
        this.currentSemester   = currentSemester;
        this.attendancePercent = 0.0;
        this.results           = new ArrayList<>();
    }

    @Override
    public String getRole() { return "STUDENT"; }

    // --- Results ---

    public void addResult(Result result) {
        results.add(result);
    }

    public List<Result> getResults() {
        return Collections.unmodifiableList(results);
    }

    // Calculates CGPA across all semesters (weighted by subject credits)
    public double calculateCGPA() {
        double totalPoints  = 0;
        int    totalCredits = 0;

        for (Result r : results) {
            int credits  = r.getSubject().getCredits();
            totalPoints += r.getGrade().getGradePoint() * credits;
            totalCredits += credits;
        }

        return totalCredits == 0 ? 0.0 : totalPoints / totalCredits;
    }

    // Results filtered to a specific semester
    public List<Result> getResultsBySemester(int semester) {
        List<Result> semResults = new ArrayList<>();
        for (Result r : results) {
            if (r.getSemester() == semester) semResults.add(r);
        }
        return semResults;
    }

    // --- Getters & Setters ---

    public String getBranch()             { return branch; }
    public int    getCurrentSemester()    { return currentSemester; }
    public double getAttendancePercent()  { return attendancePercent; }

    public void setBranch(String branch)                   { this.branch = branch; }
    public void setCurrentSemester(int sem)                { this.currentSemester = sem; }
    public void setAttendancePercent(double attendance)    { this.attendancePercent = attendance; }

    @Override
    public String toString() {
        return super.toString() +
               String.format(" | Branch: %s | Sem: %d | Attendance: %.1f%% | CGPA: %.2f",
                       branch, currentSemester, attendancePercent, calculateCGPA());
    }
}
