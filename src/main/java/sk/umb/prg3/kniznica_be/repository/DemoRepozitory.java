package sk.umb.prg3.kniznica_be.repository;

import org.springframework.data.repository.CrudRepository;
import sk.umb.prg3.kniznica_be.perzistence.DemoEntity;
import sk.umb.prg3.kniznica_be.perzistence.TestEntity;

import java.util.List;

public interface DemoRepozitory extends CrudRepository<DemoEntity, Long> {

}
