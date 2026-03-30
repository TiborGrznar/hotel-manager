package sk.umb.prg3.kniznica_be.service;

import org.springframework.stereotype.Service;
import sk.umb.prg3.kniznica_be.DTO.KnihaRequestDto;
import sk.umb.prg3.kniznica_be.DTO.VypozickyRequestDto;
import sk.umb.prg3.kniznica_be.DTO.VypozickyResponseDto;
import sk.umb.prg3.kniznica_be.model.Kniha;
import sk.umb.prg3.kniznica_be.model.Vypozicka;
import sk.umb.prg3.kniznica_be.model.Zakaznik;
import sk.umb.prg3.kniznica_be.repository.KnihaRepository;
import sk.umb.prg3.kniznica_be.repository.VypozickaRepository;
import sk.umb.prg3.kniznica_be.repository.ZakaznikRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class VypozickyService {
    private final VypozickaRepository vypozickaRepository;
    private final ZakaznikRepository zakaznikRepository;
    private final KnihaRepository knihaRepository;

    public VypozickyService(VypozickaRepository vypozickaRepository, ZakaznikRepository zakaznikRepository, KnihaRepository knihaRepository) {
        this.vypozickaRepository = vypozickaRepository;
        this.zakaznikRepository = zakaznikRepository;
        this.knihaRepository = knihaRepository;
    }

    public VypozickyResponseDto createVypozicka(VypozickyRequestDto request){

        Zakaznik zakaznik = zakaznikRepository.findById(request.getZakaznikId()).orElse(null);

        Kniha kniha = knihaRepository.findById(request.getKnihaId()).orElse(null);

        if(zakaznik == null || kniha == null){
            return null;
        }

        Vypozicka vypozicka = new Vypozicka();
        vypozicka.setZakaznikId(zakaznik.getId());
        vypozicka.setKnihaId(kniha.getId());

        Vypozicka saved = vypozickaRepository.save(vypozicka);

        return new VypozickyResponseDto(saved.getId(), zakaznik.getId(),
                zakaznik.getMeno() + " " +zakaznik.getPriezvisko(),
                kniha.getId(), kniha.getAutorMeno() + " " +  kniha.getAutorPriezvisko(),
                kniha.getNazov());
    }

    public List<VypozickyResponseDto> getAllVypozicky(){
        List<Vypozicka> vypozicky  = vypozickaRepository.findAll();

        List<VypozickyResponseDto> result = new ArrayList<>();
        for (Vypozicka vypozicka : vypozicky) {
            Zakaznik zakaznik = zakaznikRepository.findById(vypozicka.getZakaznikId()).orElse(null);
            Kniha kniha =  knihaRepository.findById(vypozicka.getKnihaId()).orElse(null);
            if(zakaznik == null || kniha == null){
                continue;
            }

            result.add(new VypozickyResponseDto(vypozicka.getId(), zakaznik.getId(),
                    zakaznik.getMeno() + " " + zakaznik.getPriezvisko(),
                    kniha.getId(), kniha.getAutorMeno() + " " + kniha.getAutorPriezvisko(),
                    kniha.getNazov()));
        }
    return result;
    }

    public VypozickyResponseDto getVypozickyById(Long id){
        Vypozicka vypozicka = vypozickaRepository.findById(id).orElse(null);

        if(vypozicka == null){
            return null;
        }

        Zakaznik zakaznik = zakaznikRepository.findById(vypozicka.getZakaznikId()).orElse(null);
        Kniha kniha =  knihaRepository.findById(vypozicka.getKnihaId()).orElse(null);

        if(zakaznik == null || kniha == null){
            return null;
        }

        return new VypozickyResponseDto(vypozicka.getId(), zakaznik.getId(),
                zakaznik.getMeno() + " " + zakaznik.getPriezvisko(),
                kniha.getId(), kniha.getAutorMeno() + " " + kniha.getAutorPriezvisko(),
                kniha.getNazov());
    }

    public void deleteVypozickyById(Long id){
        vypozickaRepository.deleteById(id);
    }
}
