package hsf.fucar.service.impl;

import hsf.fucar.entity.car.Car;
import hsf.fucar.enums.CarStatus;
import hsf.fucar.repository.CarRentalRepository;
import hsf.fucar.repository.CarRepository;
import hsf.fucar.service.CarService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;
    private final CarRentalRepository carRentalRepository;

    @Override
    public List<Car> findAll(){
        return carRepository.findAll();
    }

    @Override
    public Optional<Car> findById(Integer id){
        return carRepository.findById(id);
    }

    @Override
    public List<Car> findByStatus(CarStatus status){
        return carRepository.findByStatus(status);
    }

    @Override
    public List<Car> searchByName(String carName) {
        return carRepository.findByCarNameContainingIgnoreCase(carName);
    }

    @Override
    public Car save(Car car) {
        return carRepository.save(car);
    }

    //update or delete
    @Override
    public void deleteOrMarkUnavailable(Integer id){
        Car car = carRepository.findById(id).orElseThrow( () -> new RuntimeException("Car not found!") );

        if(carRentalRepository.findByCarCarId(id).isEmpty()){
            carRepository.deleteById(id);
            return;
        }

        car.setStatus(CarStatus.MAINTENANCE);
        carRepository.save(car);
    }

}
