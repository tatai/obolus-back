package es.tatai.obolus.back.infrastructure.exception;

public class ApiRequestException extends RuntimeException {

	public ApiRequestException(String message, Throwable cause) {
		super(message, cause);
	}

}
