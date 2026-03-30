package sk.umb.prg3.kniznica_be.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Vypozicka {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long zakaznikId;
    private Long knihaId;

    public Vypozicka(){}

    public Vypozicka(Long id, Long zakaznikId, Long knihaId) {
        this.id = id;
        this.zakaznikId = zakaznikId;
        this.knihaId = knihaId;
    }

    public Long getId() {
        return id;
    }

    public Long getZakaznikId() {
        return zakaznikId;
    }

    public Long getKnihaId() {
        return knihaId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setZakaznikId(Long zakaznikId) {
        this.zakaznikId = zakaznikId;
    }

    public void setKnihaId(Long knihaId) {
        this.knihaId = knihaId;
    }
}
