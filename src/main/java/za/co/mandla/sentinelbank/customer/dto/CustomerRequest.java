package za.co.mandla.sentinelbank.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CustomerRequest {

	@NotBlank
	@Size(max = 100)
	private String firstName;

	@NotBlank
	@Size(max = 100)
	private String lastName;

	@NotBlank
	@Email
	@Size(max = 254)
	private String email;

	@Pattern(
			regexp = "^(?:\\s*|(?:0[1-8]\\d|\\+27[ -]?[1-8]\\d)(?:\\d{7}|([ -])\\d{3}\\1\\d{4}))$",
			message = "must be a South African phone number in local or +27 format"
	)
	private String phoneNumber;

	@NotBlank
	@Pattern(regexp = "[0-9]{13}", message = "must contain exactly 13 digits")
	private String nationalId;

	public CustomerRequest() {
	}

	public CustomerRequest(String firstName, String lastName, String email, String phoneNumber, String nationalId) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.nationalId = nationalId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getNationalId() {
		return nationalId;
	}

	public void setNationalId(String nationalId) {
		this.nationalId = nationalId;
	}
}
