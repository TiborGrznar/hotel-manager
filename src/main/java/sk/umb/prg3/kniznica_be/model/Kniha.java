package sk.umb.prg3.kniznica_be.model;

public class Kniha {
    private Long id;
    private String autorMeno;
    private String autorPriezvisko;
    private String nazov;
    private String isbn;


    public Kniha() {

    }

    public Kniha(Long id, String autorMeno, String autorPriezvisko, String nazov, String isbn) {
        this.id = id;
        this.autorMeno = autorMeno;
        this.autorPriezvisko = autorPriezvisko;
        this.nazov = nazov;
        this.isbn = isbn;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getNazov() {
        return nazov;
    }

    public void setNazov(String nazov) {
        this.nazov = nazov;
    }

    public String getAutorPriezvisko() {
        return autorPriezvisko;
    }

    public void setAutorPriezvisko(String autorPriezvisko) {
        this.autorPriezvisko = autorPriezvisko;
    }

    public String getAutorMeno() {
        return autorMeno;
    }

    public void setAutorMeno(String autorMeno) {
        this.autorMeno = autorMeno;
    }
}
