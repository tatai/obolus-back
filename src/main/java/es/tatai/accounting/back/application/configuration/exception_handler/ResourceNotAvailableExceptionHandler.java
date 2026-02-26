package es.tatai.accounting.back.application.configuration.exception_handler;

import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class ResourceNotAvailableExceptionHandler {

	@ExceptionHandler(ResourceNotAvailableException.class)
	public ResponseEntity<Void> handleResourceNotAvailableException(ResourceNotAvailableException e) {
		log.error(e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}

}
