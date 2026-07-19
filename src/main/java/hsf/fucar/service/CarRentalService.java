package hsf.fucar.service;

import hsf.fucar.entity.rental.CarRental;
import hsf.fucar.enums.RentalStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CarRentalService {
    List<CarRental> findAll();

    Optional<CarRental> findById(Integer id);

    List<CarRental> findByCustomerId(Integer customerId);

    List<CarRental> findByStatus(RentalStatus status);

    List<CarRental> report(LocalDate startDate, LocalDate endDate);

    CarRental save(CarRental carRental);

    void deleteById(Integer id);
}
