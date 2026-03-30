package sk.umb.prg3.kniznica_be.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Zakaznik {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String meno;
    private String priezvisko;
    private String kontakt;

    public Zakaznik() {}

    public Zakaznik(Long id, String meno, String priezvisko, String kontakt) {
        this.id = id;
        this.meno = meno;
        this.priezvisko = priezvisko;
        this.kontakt = kontakt;
    }

    public Long getId() {
        return id;
    }

    public String getMeno() {
        return meno;
    }

    public String getPriezvisko() {
        return priezvisko;
    }

    public String getKontakt() {
        return kontakt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setMeno(String meno) {
        this.meno = meno;
    }

    public void setPriezvisko(String priezvisko) {
        this.priezvisko = priezvisko;
    }

    public void setKontakt(String kontakt) {
        this.kontakt = kontakt;
    }
}
