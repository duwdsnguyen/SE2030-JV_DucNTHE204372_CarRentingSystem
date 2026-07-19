package hsf.fucar.service;

import hsf.fucar.entity.car.CarProducer;

import java.util.List;
import java.util.Optional;

public interface CarProducerService {
    List<CarProducer> findAll();

    Optional<CarProducer> findById(Integer id);

    CarProducer save(CarProducer carProducer);

    void deleteById(Integer id);
}
