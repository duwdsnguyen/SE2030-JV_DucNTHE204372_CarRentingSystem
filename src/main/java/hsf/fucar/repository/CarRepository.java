package hsf.fucar.repository;

import hsf.fucar.entity.car.Car;
import hsf.fucar.enums.CarStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Integer> {
    List<Car> findByStatus(CarStatus status);

    List<Car> findByCarNameContainingIgnoreCase(String carName);

    List<Car> findByCarProducerProducerId(Integer id);
}
