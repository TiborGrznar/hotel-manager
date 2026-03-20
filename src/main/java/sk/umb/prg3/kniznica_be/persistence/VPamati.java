package sk.umb.prg3.kniznica_be.persistence;

import sk.umb.prg3.kniznica_be.dto.TestDto;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class VPamati {

    private final Map<Long, TestDto> testy = new HashMap<>();

    private static final AtomicLong lastId = new AtomicLong();

    // Singleton pattern
    private static VPamati instance = null;
    public static VPamati getInstance(){
        if (instance == null){
            instance = new VPamati();
        }
        return instance;
    }

    public Long vytvorTest(TestDto testDto) {
        long id = lastId.incrementAndGet();
        TestDto novy = new TestDto(id, testDto.nazov(), testDto.autor());
        testy.put(id, novy);
        return id;
    }

    public void zmenTest(Long id, TestDto testDto){
        if (testy.containsKey(id)){
            testy.put(id, testDto);
        }
    }

    public TestDto citajTest(Long id){
        return testy.get(id);
    }

    public void zmazTest(Long id){
        testy.remove(id);
    }
}
