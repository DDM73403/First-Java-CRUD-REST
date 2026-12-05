package pl.vistula.printhub.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import pl.vistula.printhub.model.Customer;
import pl.vistula.printhub.repository.CustomerRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final CustomerRepository repository;

    public DataLoader(CustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.save(new Customer("John", "Smith", "john.smith@example.com", "+48 500 100 200", "Smith Bakery"));
            repository.save(new Customer("Anna", "Kowalska", "anna.kowalska@example.com", "+48 600 200 300", null));
            repository.save(new Customer("Johnny", "Nowak", "johnny.nowak@example.com", null, "Nowak Events"));
        }
    }
}