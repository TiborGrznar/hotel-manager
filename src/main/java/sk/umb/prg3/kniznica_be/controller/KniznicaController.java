package sk.umb.prg3.kniznica_be.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sk.umb.prg3.kniznica_be.dto.TestDto;
import sk.umb.prg3.kniznica_be.service.TestService;

@RestController
public class KniznicaController {

    @Autowired
    private TestService testService;

    @GetMapping("/api/test/{id}")
    public TestDto citajTest(@PathVariable Long id) {
        System.out.println("hladam test id="+ id);
        TestDto ret = new TestDto(31L,"sdsdsd", "dfgsdfsd");
        return testService.citajTest(id);
    }

    @GetMapping ("api/test")
    public String hladajTes(@RequestParam String nazov, @RequestParam String autor) {
        System.out.println("hladam podla nazvu = " + nazov + " autor = " + autor);
        return "xyz";
    }

    @PostMapping("api/test")
    public Long vytvorTest(@RequestBody TestDto test) {
        System.out.println("vytvaram test: " + test);
        testService.vytvorTest(test);
    }

    @PutMapping("api/test/{id}")
    public void zmenTest(@PathVariable Long id, @RequestBody TestDto test) {
        testService.zmenTest(id, test);
    }

    @DeleteMapping("api/test/{id}")
    public void zmazTest(@PathVariable Long id) {
        System.out.println("mazem test id: " + id);
    }
}
