package hsf.fucar.entity.car;

import hsf.fucar.entity.rental.CarRental;
import hsf.fucar.enums.CarStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Car")
@AllArgsConstructor
@NoArgsConstructor
@Getter@Setter
public class Car{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CarID")
    private Integer carId;

    @Column(name = "CarName",  nullable = false,  length = 200)
    private String carName;

    @Column(name = "CarModelYear",   nullable = false)
    private Integer carModelYear;

    @Column(name = "Color", nullable = false,  length = 50)
    private String color;

    @Column(name = "Capacity",  nullable = false)
    private Integer capacity;

    @Column(name = "Description", nullable = false, length = 1000)
    private String description;

    @Column(name = "ImportDate", nullable = false)
    private LocalDate importDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ProducerID",  nullable = false)
    private CarProducer carProducer;

    @Column(name = "RentPrice", nullable = false, precision = 10, scale = 2)
    private BigDecimal rentPrice;

    @Column(name = "Status",  nullable = false, length = 10)
    private CarStatus status = CarStatus.AVAILABLE;

    @OneToMany(mappedBy = "car")
    private List<CarRental> carRental = new ArrayList<>();
}
