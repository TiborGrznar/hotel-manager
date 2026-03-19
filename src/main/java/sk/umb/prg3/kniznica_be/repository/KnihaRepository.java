package sk.umb.prg3.kniznica_be.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sk.umb.prg3.kniznica_be.model.Kniha;

public interface KnihaRepository extends JpaRepository<Kniha, Long> {
}
