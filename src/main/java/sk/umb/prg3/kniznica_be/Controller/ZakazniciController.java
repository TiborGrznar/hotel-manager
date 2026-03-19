package sk.umb.prg3.kniznica_be.Controller;

import org.springframework.web.bind.annotation.*;
import sk.umb.prg3.kniznica_be.DTO.ZakaznikRequestDto;
import sk.umb.prg3.kniznica_be.DTO.ZakaznikResponseDto;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/zakaznici")
public class ZakazniciController {

    @PostMapping
    public ZakaznikResponseDto createZakaznik(@RequestBody ZakaznikRequestDto request){
        return new ZakaznikResponseDto(1L, request.getZakaznikMeno() + " " + request.getZakaznikPriezvisko(), request.getZakaznikKontakt());
    }

    @GetMapping
    public List<ZakaznikResponseDto> getAllZakaznik(@RequestParam(required = false) String priezvisko){
        List<ZakaznikResponseDto> zakaznik = new ArrayList<>();
        zakaznik.add(new ZakaznikResponseDto(1L, "Janko Mrkvicka", "janko.mrkvicka@example.com"));
        zakaznik.add(new ZakaznikResponseDto(2L, "Jozko Hrach", "jazko.hrach@example.cpm"));
        return zakaznik;
    }

    @GetMapping ("/{id}")
    public ZakaznikResponseDto getZakaznikById(@PathVariable Long id){
        return new ZakaznikResponseDto(1L, "Jakno Mrkvicka", "janko.mrkvicka@example.com");
    }

    @PutMapping ("/{id}")
    public ZakaznikResponseDto updateZakaznik(@PathVariable Long id, @RequestBody ZakaznikRequestDto request){
        return new ZakaznikResponseDto (id, request.getZakaznikMeno() + " " + request.getZakaznikPriezvisko(), request.getZakaznikKontakt());
    }

    @DeleteMapping ("/{id}")
    public void deleteZakaznikById(@PathVariable Long id){

    }

}
