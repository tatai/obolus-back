package es.tatai.accounting.back.domain.exception;

public class InvalidTabularDataException extends Exception {

	public InvalidTabularDataException(String message) {
		super(message);
	}

	public InvalidTabularDataException(String message, Throwable cause) {
		super(message, cause);
	}

}

