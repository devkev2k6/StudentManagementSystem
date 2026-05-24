package sms.repository;

import sms.exception.DuplicateEntryException;
import sms.model.Student;

import java.util.*;

public class StudentRepository implements Repository<Student, String> {

    // HashMap gives O(1) lookups by student ID
    private final Map<String, Student> store = new LinkedHashMap<>();

    @Override
    public void save(Student student) {
        if (store.containsKey(student.getId())) {
            throw new DuplicateEntryException("Student ID already exists: " + student.getId());
        }
        store.put(student.getId(), student);
    }

    @Override
    public Optional<Student> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void update(Student student) {
        store.put(student.getId(), student);
    }

    @Override
    public boolean deleteById(String id) {
        return store.remove(id) != null;
    }

    @Override
    public boolean existsById(String id) {
        return store.containsKey(id);
    }

    // Retrieve all students in a given branch
    public List<Student> findByBranch(String branch) {
        List<Student> result = new ArrayList<>();
        for (Student s : store.values()) {
            if (s.getBranch().equalsIgnoreCase(branch)) result.add(s);
        }
        return result;
    }

    // Retrieve all students in a given semester
    public List<Student> findBySemester(int semester) {
        List<Student> result = new ArrayList<>();
        for (Student s : store.values()) {
            if (s.getCurrentSemester() == semester) result.add(s);
        }
        return result;
    }

    // Students with attendance below a threshold — useful for shortage warnings
    public List<Student> findByAttendanceBelow(double threshold) {
        List<Student> result = new ArrayList<>();
        for (Student s : store.values()) {
            if (s.getAttendancePercent() < threshold) result.add(s);
        }
        return result;
    }
}
