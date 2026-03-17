package sk.umb.prg3.kniznica_be.Service;

import org.springframework.stereotype.Service;
import sk.umb.prg3.kniznica_be.DTO.KnihaRequestDto;
import sk.umb.prg3.kniznica_be.DTO.KnihaResponseDto;
import sk.umb.prg3.kniznica_be.model.Kniha;


import java.util.ArrayList;
import java.util.List;

@Service
public class KnihyService {
    private final List<Kniha> knihy = new ArrayList<>();
    private Long nextId = 1L;


    public KnihaResponseDto vytvorKnihu(KnihaRequestDto request) {
        Kniha kniha = new Kniha(nextId++, request.getAutorMeno(),
                request.getAutorPriezvisko(), request.getNazov(), request.getIsbn());
        knihy.add(kniha);
        return new KnihaResponseDto(kniha.getId(), kniha.getAutorMeno() + " " + kniha.getAutorPriezvisko(),
                kniha.getNazov(), kniha.getIsbn());
    }

    public List<KnihaResponseDto> getAllKnihy(String nazov) {
        List<KnihaResponseDto> result = new ArrayList<>();
        for (Kniha kniha : this.knihy) {
            if (nazov == null || kniha.getNazov().contains(nazov)) {
                result.add(new KnihaResponseDto(kniha.getId(), kniha.getAutorMeno() + " " +
                        kniha.getAutorPriezvisko(), kniha.getNazov(), kniha.getIsbn()));
            }
        }
        return result;
    }

    public KnihaResponseDto getKnihaById(Long id) {
        for (Kniha kniha : this.knihy) {
            if (kniha.getId().equals(id)) {
                return new KnihaResponseDto(kniha.getId(), kniha.getAutorMeno() + " " +
                        kniha.getAutorPriezvisko(), kniha.getNazov(), kniha.getIsbn());
            }
        }
        return null;
    }

    public KnihaResponseDto updateKniha(Long id, KnihaRequestDto request) {
        for (Kniha kniha : this.knihy) {
            if (kniha.getId().equals(id)) {
                kniha.setAutorMeno(request.getAutorMeno());
                kniha.setAutorPriezvisko(request.getAutorPriezvisko());
                kniha.setNazov(request.getNazov());
                kniha.setIsbn(request.getIsbn());
                return new KnihaResponseDto(kniha.getId(), kniha.getAutorMeno() +
                        " " + kniha.getAutorPriezvisko(), kniha.getNazov(),
                        kniha.getIsbn());
            }
        }
        return null;
    }

    public void deleteKniha(Long id) {
        knihy.removeIf(kniha -> kniha.getId().equals(id));
    }
}
