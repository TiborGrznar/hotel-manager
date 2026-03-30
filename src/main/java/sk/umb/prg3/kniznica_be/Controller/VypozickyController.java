package sk.umb.prg3.kniznica_be.Controller;

import org.springframework.web.bind.annotation.*;
import sk.umb.prg3.kniznica_be.DTO.VypozickyRequestDto;
import sk.umb.prg3.kniznica_be.DTO.VypozickyResponseDto;
import sk.umb.prg3.kniznica_be.model.Vypozicka;
import sk.umb.prg3.kniznica_be.service.VypozickyService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/vypozicky")
public class VypozickyController {

    private final VypozickyService vypozickyService;

    public VypozickyController(VypozickyService vypozickyService) {
        this.vypozickyService = vypozickyService;
    }

    @PostMapping
    public VypozickyResponseDto createVypozicku(@RequestBody VypozickyRequestDto request){
        return vypozickyService.createVypozicka(request);
    }

    @GetMapping
    public List<VypozickyResponseDto> getAllVypozicky(){
        return vypozickyService.getAllVypozicky();
    }

    @GetMapping("/{id}")
    public VypozickyResponseDto getVypozickyById(@PathVariable Long id){
        return vypozickyService.getVypozickyById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteVypozickyById(@PathVariable Long id){
        vypozickyService.deleteVypozickyById(id);
    }


}
