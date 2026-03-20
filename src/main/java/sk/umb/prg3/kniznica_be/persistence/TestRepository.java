package sk.umb.prg3.kniznica_be.persistence;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestRepository extends CrudRepository<TestEntity, Long> {

        List<TestEntity> findByNazovContainingIgnorCase(String nazov);

        List<TestEntity> findByAutor(String autor);

}
