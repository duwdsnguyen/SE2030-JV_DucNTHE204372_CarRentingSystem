package hsf.fucar.service;

import hsf.fucar.entity.customer.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerService {
    List<Customer> findAll();

    Optional<Customer> findById(Integer id);

    Optional<Customer> findByAccountId(Integer accountId);

    Customer save(Customer customer);

    void deleteById(Integer id);
}
