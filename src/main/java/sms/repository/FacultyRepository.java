package sms.repository;

import sms.exception.DuplicateEntryException;
import sms.model.Faculty;

import java.util.*;

public class FacultyRepository implements Repository<Faculty, String> {

    private final Map<String, Faculty> store = new LinkedHashMap<>();

    @Override
    public void save(Faculty faculty) {
        if (store.containsKey(faculty.getId())) {
            throw new DuplicateEntryException("Faculty ID already exists: " + faculty.getId());
        }
        store.put(faculty.getId(), faculty);
    }

    @Override
    public Optional<Faculty> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Faculty> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void update(Faculty faculty) {
        store.put(faculty.getId(), faculty);
    }

    @Override
    public boolean deleteById(String id) {
        return store.remove(id) != null;
    }

    @Override
    public boolean existsById(String id) {
        return store.containsKey(id);
    }

    public List<Faculty> findByDepartment(String department) {
        List<Faculty> result = new ArrayList<>();
        for (Faculty f : store.values()) {
            if (f.getDepartment().equalsIgnoreCase(department)) result.add(f);
        }
        return result;
    }
}
