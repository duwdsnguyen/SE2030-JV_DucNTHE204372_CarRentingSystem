package hsf.fucar.repository;

import hsf.fucar.entity.customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    Optional<Customer> findByAccountAccountId(Integer accountId);

    Optional<Customer> findByIdentityCard(String identityCard);
}
