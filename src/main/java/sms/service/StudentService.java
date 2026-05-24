package sms.service;

import sms.exception.StudentNotFoundException;
import sms.model.*;
import sms.repository.StudentRepository;
import sms.util.IDGenerator;
import sms.util.Validator;

import java.util.Comparator;
import java.util.List;

public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student enroll(String name, String email, String phone,
                          String branch, int semester) {
        Validator.requireNonBlank(name,   "Name");
        Validator.requireValidEmail(email);
        Validator.requireValidPhone(phone);
        Validator.requireNonBlank(branch, "Branch");
        Validator.requireRange(semester, 1, 8, "Semester");

        String id      = IDGenerator.nextStudentId();
        Student student = new Student(id, name, email, phone, branch, semester);
        repo.save(student);
        return student;
    }

    public Student findById(String id) {
        return repo.findById(id)
                   .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public List<Student> findAll() {
        return repo.findAll();
    }

    public List<Student> findByBranch(String branch) {
        return repo.findByBranch(branch);
    }

    public List<Student> findBySemester(int semester) {
        return repo.findBySemester(semester);
    }

    public void updateAttendance(String id, double attendancePercent) {
        Validator.requireRange(attendancePercent, 0, 100, "Attendance");
        Student s = findById(id);
        s.setAttendancePercent(attendancePercent);
        repo.update(s);
    }

    public void addResult(String studentId, Subject subject, double score, int semester) {
        Validator.requireRange(score, 0, 100, "Score");
        Student s = findById(studentId);
        s.addResult(new Result(subject, score, semester));
        repo.update(s);
    }

    public void delete(String id) {
        if (!repo.deleteById(id)) {
            throw new StudentNotFoundException(id);
        }
    }

    // Top-N students by CGPA — useful for merit list generation
    public List<Student> getTopStudents(int n) {
        List<Student> all = repo.findAll();
        all.sort(Comparator.comparingDouble(Student::calculateCGPA).reversed());
        return all.subList(0, Math.min(n, all.size()));
    }

    public List<Student> getAttendanceDefaulters(double threshold) {
        return repo.findByAttendanceBelow(threshold);
    }
}
