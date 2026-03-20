package sk.umb.prg3.kniznica_be.persistence;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DemoRepository extends CrudRepository<DemoEntity, Long> {


}

