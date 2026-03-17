package sk.umb.prg3.kniznica_be.Controller;

import org.springframework.web.bind.annotation.*;
import sk.umb.prg3.kniznica_be.DTO.KnihaRequestDto;
import sk.umb.prg3.kniznica_be.DTO.KnihaResponseDto;
import sk.umb.prg3.kniznica_be.Service.KnihyService;
import sk.umb.prg3.kniznica_be.model.Kniha;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/knihy")
public class KnihaController {
    private final KnihyService knihyService;

    public KnihaController(KnihyService knihyService) {
        this.knihyService = knihyService;
    }

    @PostMapping
    public KnihaResponseDto createKniha(@RequestBody KnihaRequestDto request) {
        return knihyService.vytvorKnihu(request);
    }

    @GetMapping
    public List<KnihaResponseDto> getAllKnihy(@RequestParam(required = false) String nazov) {
        return knihyService.getAllKnihy(nazov);
    }

    @GetMapping("/{id}")
    public KnihaResponseDto getKnihaById(@PathVariable Long id) {
        return knihyService.getKnihaById(id);
    }

    @PutMapping("/{id}")
    public KnihaResponseDto updateKniha(@PathVariable Long id, @RequestBody KnihaRequestDto request) {
        return knihyService.updateKniha(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteKnihaById(@PathVariable Long id) {
        knihyService.deleteKniha(id);
    }

}
