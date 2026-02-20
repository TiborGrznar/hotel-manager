package sk.umb.prg3.kniznica_be.service;

import org.springframework.stereotype.Service;
import sk.umb.prg3.kniznica_be.dto.TestDto;
import sk.umb.prg3.kniznica_be.persistance.VPamati;

@Service
public class TestService {

    public Long vytvorTest(TestDto testDto){
        VPamati vPamati = VPamati.getInstance();
        return vPamati.vytvorTest(testDto);
    }

    public TestDto citajTest(Long id){
        VPamati vPamati = VPamati.getInstance();
        return vPamati.citajTest(id);
    }

    public void zmenTest(Long id, TestDto testDto){
        VPamati vPamati = VPamati.getInstance();
        vPamati.zmenTest(id, testDto);
    }

    public void zmazTest(Long id){
        VPamati vPamati = VPamati.getInstance();
        vPamati.zmazTest(id);
    }
}
