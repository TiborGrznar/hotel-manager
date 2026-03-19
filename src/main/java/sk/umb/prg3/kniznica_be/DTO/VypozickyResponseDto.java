package sk.umb.prg3.kniznica_be.DTO;

public class VypozickyResponseDto {
    private Long id;
    private Long zakaznikId;
    private String zakaznikMeno;
    private Long knihaId;
    private String knihaAutor;
    private String knihaNazov;

    public VypozickyResponseDto(Long id, Long zakaznikId, String zakaznikMeno, Long knihaId, String knihaAutor, String knihaNazov ) {
        this.id = id;
        this.zakaznikId = zakaznikId;
        this.zakaznikMeno = zakaznikMeno;
        this.knihaId = knihaId;
        this.knihaAutor = knihaAutor;
        this.knihaNazov = knihaNazov;
    }

    public Long getId() {
        return id;
    }

    public Long getZakaznikId() {
        return zakaznikId;
    }

    public String getZakaznikMeno() {
        return zakaznikMeno;
    }

    public Long getKnihaId() {
        return knihaId;
    }

    public String getKnihaAutor() {
        return knihaAutor;
    }

    public String getKnihaNazov() {
        return knihaNazov;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setZakaznikId(Long zakaznikId) {
        this.zakaznikId = zakaznikId;
    }

    public void setZakaznikMeno(String zakaznikMeno) {
        this.zakaznikMeno = zakaznikMeno;
    }

    public void setKnihaId(Long knihaId) {
        this.knihaId = knihaId;
    }

    public void setKnihaAutor(String knihaAutor) {
        this.knihaAutor = knihaAutor;
    }

    public void setKnihaNazov(String knihaNazov) {
        this.knihaNazov = knihaNazov;
    }
}
