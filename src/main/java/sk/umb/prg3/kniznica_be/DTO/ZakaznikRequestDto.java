package sk.umb.prg3.kniznica_be.DTO;

public class ZakaznikRequestDto {
    private String meno;
    private String priezvisko;
    private String kontakt;

    public ZakaznikRequestDto() {}

    public ZakaznikRequestDto(String meno, String priezvisko, String kontakt) {
        this.meno = meno;
        this.priezvisko = priezvisko;
        this.kontakt = kontakt;
    }

    public String getZakaznikMeno() {
        return meno;
    }

    public String getZakaznikPriezvisko() {
        return priezvisko;
    }

    public String getZakaznikKontakt() {
        return kontakt;
    }

    public void setZakaznikMeno(String meno) {
        this.meno = meno;
    }

    public void setZakaznikPriezvisko(String priezvisko) {
        this.priezvisko = priezvisko;
    }

    public void setZakaznikKontakt(String kontakt) {
        this.kontakt = kontakt;
    }
}
