package sk.umb.prg3.kniznica_be.DTO;

public class KnihaResponseDto {
    private long id;
    private String autor;
    private String nazov;
    private String isbn;

    public KnihaResponseDto() {

    }

    public KnihaResponseDto(long id, String autor, String nazov, String isbn) {
        this.id = id;
        this.autor = autor;
        this.nazov = nazov;
        this.isbn = isbn;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getNazov() {
        return nazov;
    }

    public void setNazov(String nazov) {
        this.nazov = nazov;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
