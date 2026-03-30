package sk.umb.prg3.kniznica_be.Controller;

import org.springframework.web.bind.annotation.*;
import sk.umb.prg3.kniznica_be.DTO.ZakaznikRequestDto;
import sk.umb.prg3.kniznica_be.DTO.ZakaznikResponseDto;
import sk.umb.prg3.kniznica_be.service.ZakazniciService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/zakaznici")
public class ZakazniciController {

    private final ZakazniciService zakazniciService;

    public ZakazniciController(ZakazniciService zakazniciService) {
        this.zakazniciService = zakazniciService;
    }

    @PostMapping
    public ZakaznikResponseDto createZakaznik(@RequestBody ZakaznikRequestDto request){
        return zakazniciService.createZakaznik(request);
    }

    @GetMapping
    public List<ZakaznikResponseDto> getAllZakaznik(@RequestParam(required = false) String priezvisko){
        return zakazniciService.getAllZakaznik(priezvisko);
    }

    @GetMapping ("/{id}")
    public ZakaznikResponseDto getZakaznikById(@PathVariable Long id){
        return zakazniciService.getZakaznikById(id);
    }

    @PutMapping ("/{id}")
    public ZakaznikResponseDto updateZakaznik(@PathVariable Long id, @RequestBody ZakaznikRequestDto request){
        return zakazniciService.updateZakaznik(id, request);
    }

    @DeleteMapping ("/{id}")
    public void deleteZakaznikById(@PathVariable Long id){
        zakazniciService.deleteZakaznikById(id);
    }

}
