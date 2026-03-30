package sk.umb.prg3.kniznica_be.DTO;

public class VypozickyRequestDto {
    private Long zakaznikId;
    private Long knihaId;

    public VypozickyRequestDto() {}

    public VypozickyRequestDto(Long zakaznikId, Long knihaId) {
        this.zakaznikId = zakaznikId;
        this.knihaId = knihaId;
    }

    public Long getZakaznikId() {
        return zakaznikId;
    }

    public Long getKnihaId() {
        return knihaId;
    }

    public void setZakaznikId(Long zakaznikId) {
        this.zakaznikId = zakaznikId;
    }

    public void setKnihaId(Long knihaId) {
        this.knihaId = knihaId;
    }
}
