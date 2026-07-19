package hsf.fucar.entity.rental;

import hsf.fucar.entity.car.Car;
import hsf.fucar.entity.customer.Customer;
import hsf.fucar.entity.review.Review;
import hsf.fucar.enums.RentalStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "CarRental")
@AllArgsConstructor
@NoArgsConstructor
@Getter@Setter
public class CarRental{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CarRenID")
    private Integer carRenId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CustomerID",  nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CarID", nullable = false)
    private Car car;

    @Column(name = "PickupDate",  nullable = false)
    private LocalDate pickupDate;

    @Column(name = "ReturnDate", nullable = false)
    private LocalDate returnDate;

    @Column(name = "RentPrice",  nullable = false, precision = 10, scale = 2)
    private BigDecimal rentPrice;

    @Column(name = "Status", nullable = false, length = 10)
    private RentalStatus status;

    @OneToOne(mappedBy = "carRental", fetch = FetchType.LAZY)
    private Review review;
}
