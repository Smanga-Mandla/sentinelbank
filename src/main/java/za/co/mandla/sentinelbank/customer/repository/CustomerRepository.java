package za.co.mandla.sentinelbank.customer.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import za.co.mandla.sentinelbank.customer.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {

	Optional<Customer> findByEmail(String email);

	boolean existsByEmail(String email);

	boolean existsByNationalId(String nationalId);
}
