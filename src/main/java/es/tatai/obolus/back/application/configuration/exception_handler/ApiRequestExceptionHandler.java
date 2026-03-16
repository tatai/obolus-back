package es.tatai.obolus.back.application.configuration.exception_handler;

import es.tatai.obolus.back.infrastructure.exception.ApiRequestException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class ApiRequestExceptionHandler {

	@ExceptionHandler(ApiRequestException.class)
	public ResponseEntity<Void> handleApiRequestException(ApiRequestException e) {
		log.error(e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
	}

}
