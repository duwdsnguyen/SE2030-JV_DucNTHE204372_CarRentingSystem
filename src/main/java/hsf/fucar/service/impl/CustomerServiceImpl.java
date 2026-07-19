package hsf.fucar.service.impl;

import hsf.fucar.entity.customer.Customer;
import hsf.fucar.repository.CustomerRepository;
import hsf.fucar.service.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public List<Customer> findAll(){
        return customerRepository.findAll();
    }

    @Override
    public Optional<Customer> findById(Integer id){
        return customerRepository.findById(id);
    }

    @Override
    public Optional<Customer> findByAccountId(Integer accountId){
        return customerRepository.findByAccountAccountId(accountId);
    }

    @Override
    public Customer save(Customer customer){
        return customerRepository.save(customer);
    }

    @Override
    public void deleteById(Integer id){
        customerRepository.deleteById(id);
    }

}
