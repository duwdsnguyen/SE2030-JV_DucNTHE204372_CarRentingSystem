package hsf.fucar.entity.car;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "CarProducer")
@AllArgsConstructor
@NoArgsConstructor
@Getter@Setter
public class CarProducer{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProducerID")
    private Integer producerId;

    @Column(name = "ProducerName",  nullable = false,  length = 100, unique = true)
    private String producerName;

    @Column(name = "Address", nullable = false, length = 200)
    private String address;

    @Column(name = "Country",  nullable = false, length = 100)
    private String country;

    @OneToMany(mappedBy = "carProducer")
    private List<Car> cars =  new ArrayList<>();
}
