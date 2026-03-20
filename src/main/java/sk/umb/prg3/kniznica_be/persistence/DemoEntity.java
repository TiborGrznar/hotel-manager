package sk.umb.prg3.kniznica_be.persistence;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DemoEntity {

    @Id
    @GeneratedValue
    private Long id;

    private String opis;

    @ManyToOne
    @JoinColumn(name = "test_id")
    private TestEntity testEntity;

}

