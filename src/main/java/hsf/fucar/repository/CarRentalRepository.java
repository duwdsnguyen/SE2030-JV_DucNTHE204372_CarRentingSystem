package hsf.fucar.repository;

import hsf.fucar.entity.rental.CarRental;
import hsf.fucar.enums.RentalStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CarRentalRepository extends JpaRepository<CarRental, Integer> {
    List<CarRental> findByCustomerCustomerId(Integer customerId);

    List<CarRental> findByCarCarId(Integer carId);

    List<CarRental> findByStatus(RentalStatus status);

    List<CarRental> findByPickupDateBetweenOrderByPickupDateDesc(LocalDate startDate, LocalDate endDate);
}
