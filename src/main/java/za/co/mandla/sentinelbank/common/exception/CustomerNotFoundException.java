package za.co.mandla.sentinelbank.common.exception;

public class CustomerNotFoundException extends RuntimeException {

	public CustomerNotFoundException() {
		super("Customer not found.");
	}
}
