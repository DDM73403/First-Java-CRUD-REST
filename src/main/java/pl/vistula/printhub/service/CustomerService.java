package pl.vistula.printhub.service;

import org.springframework.stereotype.Service;
import pl.vistula.printhub.exception.CustomerNotFoundException;
import pl.vistula.printhub.model.Customer;
import pl.vistula.printhub.repository.CustomerRepository;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public List<Customer> findAll() {
        return repository.findAll();
    }

    public List<Customer> searchByName(String name) {
        return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
    }

    public Customer findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public Customer create(Customer customer) {
        customer.setId(null);
        return repository.save(customer);
    }

    public Customer update(Long id, Customer newData) {
        Customer existing = findById(id);
        existing.setFirstName(newData.getFirstName());
        existing.setLastName(newData.getLastName());
        existing.setEmail(newData.getEmail());
        existing.setPhone(newData.getPhone());
        existing.setCompanyName(newData.getCompanyName());
        return repository.save(existing);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new CustomerNotFoundException(id);
        }
        repository.deleteById(id);
    }

    public long count() {
        return repository.count();
    }
}