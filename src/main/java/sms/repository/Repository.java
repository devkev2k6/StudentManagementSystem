package sms.repository;

import java.util.List;
import java.util.Optional;

// Generic CRUD contract — every repository implements this
public interface Repository<T, ID> {

    void        save(T entity);
    Optional<T> findById(ID id);
    List<T>     findAll();
    void        update(T entity);
    boolean     deleteById(ID id);
    boolean     existsById(ID id);
}
