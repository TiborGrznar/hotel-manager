package sk.umb.prg3.kniznica_be.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sk.umb.prg3.kniznica_be.dto.DemoDto;
import sk.umb.prg3.kniznica_be.dto.TestDto;
import sk.umb.prg3.kniznica_be.service.TestService;

import java.util.List;


@RestController
public class TestController {

    @Autowired
    private TestService testService;

    @PostMapping("/api/knihy")
    public long vytvorKnihu(@RequestBody TestDto kniha) {
        System.out.println("Vytvaram knihu = " + kniha);
        return testService.vytvorTest(kniha);
    }

    @GetMapping("/api/knihy")
    public List<TestDto> zoznamKnih(@RequestParam(required = false) String nazov) {
        System.out.println("Knihy : ");
        return testService.hladaj(nazov);
    }

    @PutMapping
    public void zmenTest(@PathVariable Long id, @RequestParam TestDto test){
        testService.zmenTest(id, test);
    }

    @DeleteMapping
    public void zmazTest(@PathVariable Long id) {
        testService.zmazTest(id);
    }

    @GetMapping
    public List<DemoDto> hladajDema(){
        return testService.citajVsetkyDemo();
    }

    @PostMapping
    public Long vytvorDemo(@RequestBody DemoDto demoDto){
        return testService.vytvorDemo(demoDto);
    }
}

