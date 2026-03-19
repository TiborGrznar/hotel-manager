package sk.umb.prg3.kniznica_be.Controller;

import org.springframework.web.bind.annotation.*;
import sk.umb.prg3.kniznica_be.DTO.VypozickyRequestDto;
import sk.umb.prg3.kniznica_be.DTO.VypozickyResponseDto;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/vypozicky")
public class VypozickyController {

    @PostMapping
    public VypozickyResponseDto createVypozicku(@RequestBody VypozickyRequestDto request){
        return new VypozickyResponseDto(1L, request.getZakaznikId(), "Janko Mrkvicak", request.getKnihaId(),
                "J. R. R. Tolkien", "Hobbit");
    }

    @GetMapping
    public List<VypozickyResponseDto> getAllVypozicky(){
        List<VypozickyResponseDto> vypozicky = new ArrayList<>();
        vypozicky.add(new VypozickyResponseDto(1L, 1L, "janko hrasko", 2L, "J. R. R. Tolkien", "Hobbit"));
        vypozicky.add(new VypozickyResponseDto(2L,2L, "jozko hrach", 3L, "Peter Lynch", "One up on Wll Street"));
        return vypozicky;
    }

    @GetMapping("/{id}")
    public VypozickyResponseDto getVypozickyById(@PathVariable Long id){
        return new VypozickyResponseDto(id, 3L, "janko hrasko", 2L, "J.R.R.Tolkiel", "Hobbit");
    }

    @DeleteMapping("/{id}")
    public void deleteVypozickyById(@PathVariable Long id){

    }


}
