package sk.umb.prg3.kniznica_be.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import sk.umb.prg3.kniznica_be.perzistence.TestEntity;

import java.util.List;

@Repository
public interface TestRepository extends CrudRepository<TestEntity, Long> {
    List<TestEntity> findByNazovContainingIgnoreCase(String nazov);
}
