package pl.vistula.printhub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.vistula.printhub.model.Customer;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    List<Customer> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName, String lastName);
}