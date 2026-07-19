package hsf.fucar.repository;

import hsf.fucar.entity.car.CarProducer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CarProducerRepository extends JpaRepository<CarProducer, Integer> {
    Optional<CarProducer> findByProducerName(String producerName);
}
