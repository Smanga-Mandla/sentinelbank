package za.co.mandla.sentinelbank.customer.dto;

import java.time.Instant;
import java.util.UUID;

public class CustomerResponse {

	private final UUID id;
	private final String firstName;
	private final String lastName;
	private final String email;
	private final String phoneNumber;
	private final Instant createdAt;

	public CustomerResponse(UUID id, String firstName, String lastName, String email, String phoneNumber,
			Instant createdAt) {
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.createdAt = createdAt;
	}

	public UUID getId() {
		return id;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getEmail() {
		return email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}
}
