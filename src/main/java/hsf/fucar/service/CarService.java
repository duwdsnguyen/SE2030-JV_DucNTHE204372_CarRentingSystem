package hsf.fucar.service;

import hsf.fucar.entity.car.Car;
import hsf.fucar.enums.CarStatus;

import java.util.List;
import java.util.Optional;

public interface CarService {
    List<Car> findAll();

    Optional<Car> findById(Integer id);

    List<Car> findByStatus(CarStatus status);

    List<Car> searchByName(String carName);

    Car save(Car car);

    //update or delete
    void deleteOrMarkUnavailable(Integer id);
}
