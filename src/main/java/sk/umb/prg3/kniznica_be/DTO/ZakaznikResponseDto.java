package sk.umb.prg3.kniznica_be.DTO;

public class ZakaznikResponseDto {
    private Long id;
    private String meno;
    private String kontakt;

    public ZakaznikResponseDto(Long id, String meno, String kontakt) {
        this.id = id;
        this.meno = meno;
        this.kontakt = kontakt;
    }

    public Long getId() {
        return id;
    }

    public String getMeno() {
        return meno;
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

    public void setKontakt(String kontakt) {
        this.kontakt = kontakt;
    }
}
