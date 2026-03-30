package sk.umb.prg3.kniznica_be.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sk.umb.prg3.kniznica_be.model.Vypozicka;
import sk.umb.prg3.kniznica_be.model.Zakaznik;

import java.util.List;

public interface VypozickaRepository extends JpaRepository<Vypozicka,Long> {}
