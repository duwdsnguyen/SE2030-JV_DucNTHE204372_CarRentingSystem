package hsf.fucar.service.impl;

import hsf.fucar.entity.rental.CarRental;
import hsf.fucar.enums.RentalStatus;
import hsf.fucar.repository.CarRentalRepository;
import hsf.fucar.service.CarRentalService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class CarRentalServiceImpl implements CarRentalService {
    private final CarRentalRepository carRentalRepository;

    @Override
    public List<CarRental> findAll() {
        return carRentalRepository.findAll();
    }

    @Override
    public Optional<CarRental> findById(Integer id) {
        return carRentalRepository.findById(id);
    }

    @Override
    public List<CarRental> findByCustomerId(Integer customerId) {
        return carRentalRepository.findByCustomerCustomerId(customerId);
    }

    @Override
    public List<CarRental> findByStatus(RentalStatus status) {
        return carRentalRepository.findByStatus(status);
    }

    @Override
    public List<CarRental> report(LocalDate startDate, LocalDate endDate) {
        return carRentalRepository.findByPickupDateBetweenOrderByPickupDateDesc(startDate, endDate);
    }

    @Override
    public CarRental save(CarRental carRental) {
        return carRentalRepository.save(carRental);
    }

    @Override
    public void deleteById(Integer id) {
        carRentalRepository.deleteById(id);
    }
}
