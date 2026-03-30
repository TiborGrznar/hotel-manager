package sk.umb.prg3.kniznica_be.service;

import org.springframework.stereotype.Service;
import sk.umb.prg3.kniznica_be.DTO.ZakaznikRequestDto;
import sk.umb.prg3.kniznica_be.DTO.ZakaznikResponseDto;
import sk.umb.prg3.kniznica_be.model.Zakaznik;
import sk.umb.prg3.kniznica_be.repository.ZakaznikRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ZakazniciService {

    private final ZakaznikRepository zakaznikRepository;

    public ZakazniciService(ZakaznikRepository zakaznikRepository) {
        this.zakaznikRepository = zakaznikRepository;
    }

    public ZakaznikResponseDto createZakaznik(ZakaznikRequestDto request) {
        Zakaznik zakaznik = new Zakaznik();
        zakaznik.setMeno(request.getZakaznikMeno());
        zakaznik.setPriezvisko(request.getZakaznikPriezvisko());
        zakaznik.setKontakt(request.getZakaznikKontakt());

        Zakaznik saved = zakaznikRepository.save(zakaznik);

        return new ZakaznikResponseDto(saved.getId(), saved.getMeno() + " " + saved.getPriezvisko(), saved.getKontakt());
    }

    public List<ZakaznikResponseDto> getAllZakaznik(String priezvisko) {
        List<Zakaznik> zakaznik;

        if (priezvisko == null) {
            zakaznik = zakaznikRepository.findAll();
        } else {
            zakaznik = zakaznikRepository.findByPriezviskoContainingIgnoreCase(priezvisko);
        }

        List<ZakaznikResponseDto> zakaznikResponseDto = new ArrayList<>();
        for (Zakaznik zak : zakaznik) {
            zakaznikResponseDto.add(new ZakaznikResponseDto(zak.getId(), zak.getMeno() + " " + zak.getPriezvisko(), zak.getKontakt()));
        }

        return zakaznikResponseDto;
    }

    public ZakaznikResponseDto getZakaznikById(Long id){
        Zakaznik zakaznik = zakaznikRepository.findById(id).orElse(null);

        if (zakaznik == null) {
            return null;
        }

        return new ZakaznikResponseDto(zakaznik.getId(), zakaznik.getMeno() + " " + zakaznik.getPriezvisko(), zakaznik.getKontakt());
    }

    public ZakaznikResponseDto updateZakaznik(Long id, ZakaznikRequestDto request) {
        Zakaznik zakaznik = zakaznikRepository.findById(id).orElse(null);

        if (zakaznik == null) {
            return null;
        }

        zakaznik.setMeno(request.getZakaznikMeno());
        zakaznik.setPriezvisko(request.getZakaznikPriezvisko());
        zakaznik.setKontakt(request.getZakaznikKontakt());

        Zakaznik saved = zakaznikRepository.save(zakaznik);

        return new ZakaznikResponseDto(saved.getId(), saved.getMeno() + " " + saved.getPriezvisko(), saved.getKontakt());
    }

    public void deleteZakaznikById(Long id) {
        zakaznikRepository.deleteById(id);
    }
}
