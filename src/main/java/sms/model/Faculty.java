package sms.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Faculty extends Person {

    private String        department;
    private String        designation;
    private List<Subject> assignedSubjects;

    public Faculty(String id, String name, String email, String phone,
                   String department, String designation) {
        super(id, name, email, phone);
        this.department      = department;
        this.designation     = designation;
        this.assignedSubjects = new ArrayList<>();
    }

    @Override
    public String getRole() { return "FACULTY"; }

    public void assignSubject(Subject subject) {
        assignedSubjects.add(subject);
    }

    public List<Subject> getAssignedSubjects() {
        return Collections.unmodifiableList(assignedSubjects);
    }

    public String getDepartment()  { return department; }
    public String getDesignation() { return designation; }

    public void setDepartment(String department)   { this.department  = department; }
    public void setDesignation(String designation) { this.designation = designation; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Dept: %s | %s", department, designation);
    }
}
