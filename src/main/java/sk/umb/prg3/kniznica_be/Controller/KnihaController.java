package sk.umb.prg3.kniznica_be.Controller;

import org.springframework.web.bind.annotation.*;
import sk.umb.prg3.kniznica_be.DTO.KnihaRequestDto;
import sk.umb.prg3.kniznica_be.DTO.KnihaResponseDto;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/knihy")
public class KnihaController {

    @PostMapping
    public KnihaResponseDto createKniha(@RequestBody KnihaRequestDto request) {
        return new KnihaResponseDto(1L, request.getAutorMeno() + " " + request.getAutorPriezvisko(),
                request.getNazov(), request.getIsbn());
    }

    @GetMapping
    public List<KnihaResponseDto> getAllKnihy(@RequestParam(required = false) String nazov) {
        List<KnihaResponseDto> knihy = new ArrayList<>();
        knihy.add(new KnihaResponseDto(1L, "Peter Lynch", "One up on Wall Street", "ISBN12A69C"));
        knihy.add(new KnihaResponseDto(2L, "J.R.R. Tolkien", "Hobbit", "ISBN99B12C"));
        return knihy;
    }

    @GetMapping("/{id}")
    public KnihaResponseDto getKnihaById(@PathVariable Long id) {
        return new KnihaResponseDto(1L, "Peter Lynch", "One up on Wall Street", "ISBN12A69C");
    }

    @PutMapping("/{id}")
    public KnihaResponseDto updateKniha(@PathVariable Long id, @RequestBody KnihaRequestDto request) {
        return new KnihaResponseDto(id, request.getAutorMeno() + " " + request.getAutorPriezvisko(),
                request.getNazov(), request.getIsbn());
    }

    @DeleteMapping("/{id}")
    public void deleteKnihaById(@PathVariable Long id) {

    }

}
