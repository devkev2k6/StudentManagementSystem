package sms.service;

import sms.exception.InvalidDataException;
import sms.model.Subject;
import sms.repository.SubjectRepository;
import sms.util.IDGenerator;
import sms.util.Validator;

import java.util.List;
import java.util.Optional;

public class SubjectService {

    private final SubjectRepository repo;

    public SubjectService(SubjectRepository repo) {
        this.repo = repo;
    }

    public Subject addSubject(String codePrefix, String name, int credits) {
        Validator.requireNonBlank(name, "Subject name");
        Validator.requireRange(credits, 1, 6, "Credits");

        String  code    = IDGenerator.nextSubjectCode(codePrefix);
        Subject subject = new Subject(code, name, credits);
        repo.save(subject);
        return subject;
    }

    public Subject findByCode(String code) {
        return repo.findById(code)
                   .orElseThrow(() -> new InvalidDataException("Subject not found: " + code));
    }

    public Optional<Subject> tryFindByCode(String code) {
        return repo.findById(code);
    }

    public List<Subject> findAll() {
        return repo.findAll();
    }
}
