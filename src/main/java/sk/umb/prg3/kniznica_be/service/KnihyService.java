package sk.umb.prg3.kniznica_be.service;

import org.springframework.stereotype.Service;
import sk.umb.prg3.kniznica_be.DTO.KnihaRequestDto;
import sk.umb.prg3.kniznica_be.DTO.KnihaResponseDto;
import sk.umb.prg3.kniznica_be.model.Kniha;
import sk.umb.prg3.kniznica_be.repository.KnihaRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class KnihyService {
    private final KnihaRepository knihaRepository;

    public KnihyService(KnihaRepository knihaRepository) {
        this.knihaRepository = knihaRepository;
    }

    public KnihaResponseDto vytvorKnihu(KnihaRequestDto request) {
        Kniha kniha = new Kniha();
        kniha.setAutorMeno(request.getAutorMeno());
        kniha.setAutorPriezvisko(request.getAutorPriezvisko());
        kniha.setNazov(request.getNazov());
        kniha.setIsbn(request.getIsbn());

        Kniha saved = knihaRepository.save(kniha);

        return new KnihaResponseDto(saved.getId(),
                saved.getAutorMeno() + " " + saved.getAutorPriezvisko(),
                saved.getNazov(), saved.getIsbn());
    }


    public List<KnihaResponseDto> getAllKnihy(String nazov) {
        List<Kniha> knihy;

        if (nazov == null) {
            knihy = knihaRepository.findAll();
        } else {
            knihy = knihaRepository.findByNazovContainingIgnoreCase(nazov);
        }

        List<KnihaResponseDto> result = new ArrayList<>();
        for (Kniha kniha : knihy) {
            result.add(new KnihaResponseDto(kniha.getId(),
                    kniha.getAutorMeno() + " " + kniha.getAutorPriezvisko(),
                    kniha.getNazov(), kniha.getIsbn()));
        }
        return result;
    }


    public KnihaResponseDto getKnihaById(Long id) {
        Kniha kniha = knihaRepository.findById(id).orElse(null);

        if (kniha == null) {
            return null;
        }

        return new KnihaResponseDto(kniha.getId(),kniha.getAutorMeno() + " " + kniha.getAutorPriezvisko(),
                kniha.getNazov(), kniha.getIsbn());
    }


    public KnihaResponseDto updateKniha(Long id, KnihaRequestDto request) {
        Kniha kniha = knihaRepository.findById(id).orElse(null);

        if (kniha == null) {
            return null;
        }

        kniha.setAutorMeno(request.getAutorMeno());
        kniha.setAutorPriezvisko(request.getAutorPriezvisko());
        kniha.setNazov(request.getNazov());
        kniha.setIsbn(request.getIsbn());

        Kniha saved = knihaRepository.save(kniha);

        return new KnihaResponseDto(saved.getId(),
                saved.getAutorMeno() + " " + saved.getAutorPriezvisko(),
                saved.getNazov(), saved.getIsbn());
    }


    public void deleteKniha(Long id) {
        knihaRepository.deleteById(id);
    }
}



