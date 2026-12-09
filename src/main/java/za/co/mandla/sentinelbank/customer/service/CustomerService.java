package za.co.mandla.sentinelbank.customer.service;

import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.mandla.sentinelbank.common.exception.CustomerAlreadyExistsException;
import za.co.mandla.sentinelbank.common.exception.CustomerNotFoundException;
import za.co.mandla.sentinelbank.customer.dto.CustomerRequest;
import za.co.mandla.sentinelbank.customer.dto.CustomerResponse;
import za.co.mandla.sentinelbank.customer.entity.Customer;
import za.co.mandla.sentinelbank.customer.repository.CustomerRepository;

@Service
public class CustomerService {

	private final CustomerRepository customerRepository;

	public CustomerService(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}

	@Transactional
	public CustomerResponse registerCustomer(CustomerRequest request) {
		if (customerRepository.existsByEmail(request.getEmail())) {
			throw new CustomerAlreadyExistsException("A customer with the supplied email already exists.");
		}
		if (customerRepository.existsByNationalId(request.getNationalId())) {
			throw new CustomerAlreadyExistsException("A customer with the supplied national ID already exists.");
		}

		Customer customer = new Customer(
				request.getFirstName(),
				request.getLastName(),
				request.getEmail(),
				request.getPhoneNumber(),
				request.getNationalId()
		);
		return toResponse(customerRepository.save(customer));
	}

	@Transactional(readOnly = true)
	public CustomerResponse getCustomerById(UUID id) {
		Customer customer = customerRepository.findById(id)
				.orElseThrow(CustomerNotFoundException::new);
		return toResponse(customer);
	}

	@Transactional(readOnly = true)
	public List<CustomerResponse> getAllCustomers() {
		return customerRepository.findAll()
				.stream()
				.map(this::toResponse)
				.toList();
	}

	private CustomerResponse toResponse(Customer customer) {
		return new CustomerResponse(
				customer.getId(),
				customer.getFirstName(),
				customer.getLastName(),
				customer.getEmail(),
				customer.getPhoneNumber(),
				customer.getCreatedAt()
		);
	}
}
