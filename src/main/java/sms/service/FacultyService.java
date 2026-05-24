package sms.service;

import sms.exception.FacultyNotFoundException;
import sms.model.Faculty;
import sms.model.Subject;
import sms.repository.FacultyRepository;
import sms.util.IDGenerator;
import sms.util.Validator;

import java.util.List;

public class FacultyService {

    private final FacultyRepository repo;

    public FacultyService(FacultyRepository repo) {
        this.repo = repo;
    }

    public Faculty addFaculty(String name, String email, String phone,
                               String department, String designation) {
        Validator.requireNonBlank(name,        "Name");
        Validator.requireValidEmail(email);
        Validator.requireValidPhone(phone);
        Validator.requireNonBlank(department,  "Department");
        Validator.requireNonBlank(designation, "Designation");

        String  id      = IDGenerator.nextFacultyId();
        Faculty faculty = new Faculty(id, name, email, phone, department, designation);
        repo.save(faculty);
        return faculty;
    }

    public Faculty findById(String id) {
        return repo.findById(id)
                   .orElseThrow(() -> new FacultyNotFoundException(id));
    }

    public List<Faculty> findAll() {
        return repo.findAll();
    }

    public List<Faculty> findByDepartment(String department) {
        return repo.findByDepartment(department);
    }

    public void assignSubject(String facultyId, Subject subject) {
        Faculty f = findById(facultyId);
        f.assignSubject(subject);
        repo.update(f);
    }

    public void delete(String id) {
        if (!repo.deleteById(id)) {
            throw new FacultyNotFoundException(id);
        }
    }
}
