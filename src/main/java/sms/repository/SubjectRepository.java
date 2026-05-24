package sms.repository;

import sms.exception.DuplicateEntryException;
import sms.model.Subject;

import java.util.*;

public class SubjectRepository implements Repository<Subject, String> {

    private final Map<String, Subject> store = new LinkedHashMap<>();

    @Override
    public void save(Subject subject) {
        if (store.containsKey(subject.getSubjectCode())) {
            throw new DuplicateEntryException("Subject code already exists: " + subject.getSubjectCode());
        }
        store.put(subject.getSubjectCode(), subject);
    }

    @Override
    public Optional<Subject> findById(String code) {
        return Optional.ofNullable(store.get(code));
    }

    @Override
    public List<Subject> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void update(Subject subject) {
        store.put(subject.getSubjectCode(), subject);
    }

    @Override
    public boolean deleteById(String code) {
        return store.remove(code) != null;
    }

    @Override
    public boolean existsById(String code) {
        return store.containsKey(code);
    }
}
