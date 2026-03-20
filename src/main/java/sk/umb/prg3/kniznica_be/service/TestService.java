package sk.umb.prg3.kniznica_be.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sk.umb.prg3.kniznica_be.dto.DemoDto;
import sk.umb.prg3.kniznica_be.dto.TestDto;
import sk.umb.prg3.kniznica_be.persistence.DemoEntity;
import sk.umb.prg3.kniznica_be.persistence.DemoRepository;
import sk.umb.prg3.kniznica_be.persistence.TestEntity;
import sk.umb.prg3.kniznica_be.persistence.TestRepository;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Service
public class TestService {

    @Autowired
    private TestRepository testRepository;

    @Autowired
    private DemoRepository demoRepository;

    public List<TestDto> hladaj(String nazov){
        Iterable<TestEntity>testEntities = testRepository.findByNazovContainingIgnorCase(nazov);
        List<TestDto> testDtos = new LinkedList<>();
        for(TestEntity testEntity : testEntities){
            testDtos.add(new TestDto(testEntity.getId(),testEntity.getAutor(),testEntity.getNazov()));
        }
        return testDtos;
    }

    public long vytvorTest(TestDto testDto){
        TestEntity testEntity = new TestEntity();
        testEntity.setNazov(testDto.nazov());
        testEntity.setAutor(testDto.autor());
        testRepository.save(testEntity);
        //TODO return
        return testEntity.getId();
    }

    public TestDto citajTest(Long id){
        Optional<TestEntity> testEntityOptional = testRepository.findById(id);
        if(testEntityOptional.isEmpty()) {
            throw new RuntimeException("Test id " + id + " nebol najdeny");
        }

        TestEntity testEntity = testEntityOptional.get();
        TestDto testDto = new TestDto(testEntity.getId(), testEntity.getNazov(), testEntity.getAutor());
        return testDto;
    }

    public void zmenTest(Long id, TestDto testDto){
        TestEntity testEntity = new TestEntity();
        testEntity.setId(id);
        testEntity.setNazov(testDto.nazov());
        testEntity.setAutor(testDto.autor());
        testRepository.save(testEntity);
    }

    public void zmazTest(Long id){
        testRepository.deleteById(id);
    }

    public Long vytvorDemo(DemoDto demoDto){
        TestEntity testEntity = new TestEntity();
        testEntity.setNazov(demoDto.testDto().nazov());
        testEntity.setAutor(demoDto.testDto().autor());
        testRepository.save(testEntity);

        DemoEntity demoEntity = new DemoEntity();
        demoEntity.setOpis(demoDto.opis());
        demoEntity.setTestEntity(testEntity);
        demoRepository.save(demoEntity);

        return demoEntity.getId();
    }

    public List<DemoDto> citajVsetkyDemo() {
        List<DemoDto> demoDtos = new LinkedList<>();
        for (DemoEntity demoEntity : demoRepository.findAll()){
            TestDto testDto = new TestDto(demoEntity.getTestEntity().getId(), demoEntity.getTestEntity().getNazov(), demoEntity.getTestEntity().getAutor());
            DemoDto demoDto = new DemoDto(demoEntity.getId(), demoEntity.getOpis(), testDto);
            demoDtos.add(demoDto);
        }
        return demoDtos;
    }
}