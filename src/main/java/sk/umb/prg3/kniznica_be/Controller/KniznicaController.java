package sk.umb.prg3.kniznica_be.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sk.umb.prg3.kniznica_be.DTO.DemoDto;
import sk.umb.prg3.kniznica_be.DTO.TestDto;
import sk.umb.prg3.kniznica_be.service.TestService;

import java.util.List;

@RestController
public class KniznicaController {

    @Autowired
    private TestService testService;

    @GetMapping("/api/test{id}")
    public List<TestDto> hladaj() {
        return testService.hladaj("x");
    }

    @GetMapping("api/test")
    public List<TestDto> hladajTest(@RequestParam String nazov, @RequestParam(required = false) String autor) {
        return testService.hladaj(nazov);
    }

    @PostMapping("api/test")
    public Long vytvorTest(@RequestBody TestDto testDto) {
        return testService.vytvorTest(testDto);
    }

    @DeleteMapping
    public void zmazTest(@PathVariable Long id) {
        testService.zmazTest(id);
    }

    @GetMapping("api/demo")
    public List<DemoDto> hladajDemo() {
        return testService.citajVsetkyDemo();
    }

    @PostMapping("api/demo")
    public Long vytvorDemo(@RequestBody DemoDto demoDto) {
        return testService.vytvorDemoEntity(demoDto);
    }




}
