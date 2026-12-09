package za.co.mandla.sentinelbank.common.exception;

public class CustomerAlreadyExistsException extends RuntimeException {

	public CustomerAlreadyExistsException(String message) {
		super(message);
	}
}
