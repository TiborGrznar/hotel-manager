package sk.umb.prg3.kniznica_be.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sk.umb.prg3.kniznica_be.DTO.KnihaRequestDto;
import sk.umb.prg3.kniznica_be.DTO.KnihaResponseDto;

@RestController
@RequestMapping("api/knihy")
public class KnihaController {

    @PostMapping
    public KnihaResponseDto vytvorKnihu(@RequestBody KnihaRequestDto request) {
        return new KnihaResponseDto(1L, request.getAutorMeno() + " " + request.getAutorPriezvisko(),
                request.getNazov(), request.getIsbn());
    }



}
