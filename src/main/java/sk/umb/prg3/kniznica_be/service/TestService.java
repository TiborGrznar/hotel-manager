package sk.umb.prg3.kniznica_be.service;

import org.aspectj.weaver.ast.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sk.umb.prg3.kniznica_be.DTO.DemoDto;
import sk.umb.prg3.kniznica_be.DTO.TestDto;
import sk.umb.prg3.kniznica_be.perzistence.DemoEntity;
import sk.umb.prg3.kniznica_be.perzistence.TestEntity;
import sk.umb.prg3.kniznica_be.perzistence.VPamati;
import sk.umb.prg3.kniznica_be.repository.DemoRepozitory;
import sk.umb.prg3.kniznica_be.repository.TestRepository;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Service
public class TestService {
    @Autowired
    private TestRepository testRepository;

    @Autowired
    private DemoRepozitory demoRepository;

    public List<TestDto> hladaj(String nazov) {

        Iterable<TestEntity> testEntities = testRepository.findByNazovContainingIgnoreCase(nazov);
        List<TestDto> testDtos = new LinkedList<>();

        for (TestEntity testEntity : testEntities) {
            testDtos.add(new TestDto(testEntity.getId(), testEntity.getNazov(), testEntity.getAutor()));
        }
        return testDtos;

    }

    public Long vytvorTest(TestDto testDto) {
        TestEntity testEntity = new TestEntity();
        testEntity.setNazov(testDto.nazov());
        testEntity.setAutor(testDto.autor());
        testRepository.save(testEntity);
        return testEntity.getId();
    }

    public TestDto citajTest(Long id) {
        Optional<TestEntity> testEntityOptional = testRepository.findById(id);
        if (testEntityOptional.isEmpty()) {
            throw new RuntimeException("Test id " + id + " nebol najdeny");
        }

        TestEntity testEntity = testEntityOptional.get();
        TestDto testDto = new TestDto(testEntity.getId(), testEntity.getNazov(), testEntity.getAutor());
        return testDto;
    }

    public void zmenTest(Long id, TestDto testDto) {
        TestEntity testEntity = new TestEntity();
        testEntity.setId(id);
        testEntity.setNazov(testDto.nazov());
        testEntity.setAutor(testDto.autor());
        testRepository.save(testEntity);
    }

    public void zmazTest(Long id) {
        testRepository.deleteById(id);
    }


    public Long vytvorDemoEntity(DemoDto demoDto) {
        TestEntity testEntity = new TestEntity();
        testEntity.setNazov(demoDto.testDto().nazov());
        testEntity.setAutor(demoDto.testDto().autor());
        testRepository.save(testEntity);

        DemoEntity demoEntity = new DemoEntity();
        demoEntity.setOpis(demoEntity.getOpis());
        demoRepository.save(demoEntity);
        demoEntity.setTestEntity(testEntity);

        return demoEntity.getId();
    }

    public List<DemoDto> citajVsetkyDemo() {

        List<DemoDto> demoDtos = new LinkedList<>();

        for (DemoEntity demoEntity : demoRepository.findAll()) {
            TestDto testDto = new TestDto(demoEntity.getTestEntity().getId(),
                    demoEntity.getTestEntity().getNazov(), demoEntity.getTestEntity().getAutor());
            DemoDto demoDto = new DemoDto(demoEntity.getId(), demoEntity.getOpis(), testDto);
            demoDtos.add(demoDto);
        }
        return demoDtos;
    }
}



