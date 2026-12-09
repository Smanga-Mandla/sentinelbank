package za.co.mandla.sentinelbank.common.exception;

import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import java.util.Objects;
import java.util.stream.Collectors;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler(CustomerAlreadyExistsException.class)
	public ResponseEntity<ApiError> handleCustomerAlreadyExists(HttpServletRequest request) {
		return createResponse(
				HttpStatus.CONFLICT,
				"A customer with the supplied email or national ID already exists.",
				request.getRequestURI()
		);
	}

	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<ApiError> handleCustomerNotFound(HttpServletRequest request) {
		return createResponse(HttpStatus.NOT_FOUND, "Customer not found.", request.getRequestURI());
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleUnexpectedException(HttpServletRequest request) {
		return createResponse(
				HttpStatus.INTERNAL_SERVER_ERROR,
				"An unexpected error occurred.",
				request.getRequestURI()
		);
	}

	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(
			MethodArgumentNotValidException exception,
			HttpHeaders headers,
			HttpStatusCode status,
			WebRequest request) {
		String message = exception.getBindingResult().getFieldErrors()
				.stream()
				.map(error -> error.getField() + ": "
						+ Objects.requireNonNullElse(error.getDefaultMessage(), "is invalid"))
				.distinct()
				.sorted()
				.collect(Collectors.joining("; "));
		if (message.isEmpty()) {
			message = "Request validation failed.";
		}

		return createResponse(status, message, getRequestPath(request), headers);
	}

	@Override
	protected ResponseEntity<Object> handleExceptionInternal(
			Exception exception,
			Object body,
			HttpHeaders headers,
			HttpStatusCode status,
			WebRequest request) {
		String message = status.is5xxServerError()
				? "An unexpected error occurred."
				: "The request could not be processed.";
		return createResponse(status, message, getRequestPath(request), headers);
	}

	private ResponseEntity<ApiError> createResponse(HttpStatus status, String message, String path) {
		return ResponseEntity.status(status)
				.body(createBody(status, message, path));
	}

	private ResponseEntity<Object> createResponse(
			HttpStatusCode status,
			String message,
			String path,
			HttpHeaders headers) {
		return new ResponseEntity<>(createBody(status, message, path), headers, status);
	}

	private ApiError createBody(HttpStatusCode status, String message, String path) {
		HttpStatus resolvedStatus = HttpStatus.resolve(status.value());
		String error = resolvedStatus == null ? "HTTP Error" : resolvedStatus.getReasonPhrase();
		return new ApiError(Instant.now(), status.value(), error, message, path);
	}

	private String getRequestPath(WebRequest request) {
		if (request instanceof ServletWebRequest servletWebRequest) {
			return servletWebRequest.getRequest().getRequestURI();
		}
		return request.getDescription(false);
	}

	public record ApiError(Instant timestamp, int status, String error, String message, String path) {
	}
}
