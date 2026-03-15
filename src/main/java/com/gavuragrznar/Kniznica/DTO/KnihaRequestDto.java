package com.gavuragrznar.Kniznica.DTO;

public class KnihaRequestDto {
    private String autorMeno;
    private String autorPriezvisko;
    private String nazov;
    private String isbn;


    public KnihaRequestDto() {
    }
    public KnihaRequestDto(String autorMeno, String autorPriezvisko, String nazov, String isbn) {
        this.autorMeno = autorMeno;
        this.autorPriezvisko = autorPriezvisko;
        this.nazov = nazov;
        this.isbn = isbn;
    }


    public String getAutorMeno() {
        return autorMeno;
    }

    public void setAutorMeno(String autorMeno) {
        this.autorMeno = autorMeno;
    }

    public String getAutorPriezvisko() {
        return autorPriezvisko;
    }

    public void setAutorPriezvisko(String autorPriezvisko) {
        this.autorPriezvisko = autorPriezvisko;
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
