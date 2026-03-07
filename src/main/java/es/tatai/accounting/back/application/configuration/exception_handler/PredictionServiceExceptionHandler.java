package es.tatai.accounting.back.application.configuration.exception_handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;

@RestControllerAdvice
public class PredictionServiceExceptionHandler {

	private static final Logger log = LoggerFactory.getLogger(PredictionServiceExceptionHandler.class);

	@ExceptionHandler(IOException.class)
	public ResponseEntity<Void> handleIOException(IOException e) {
		log.error(e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
	}

}
