package hsf.fucar.service.impl;

import hsf.fucar.entity.car.CarProducer;
import hsf.fucar.repository.CarProducerRepository;
import hsf.fucar.service.CarProducerService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class CarProducerServiceImpl implements CarProducerService {

    private final CarProducerRepository carProducerRepository;

    @Override
    public List<CarProducer> findAll(){
        return carProducerRepository.findAll();
    }

    @Override
    public Optional<CarProducer> findById(Integer id){
        return carProducerRepository.findById(id);
    }

    @Override
    public CarProducer save(CarProducer carProducer){
        return carProducerRepository.save(carProducer);
    }

    @Override
    public void deleteById(Integer id){
        carProducerRepository.deleteById(id);
    }

}
