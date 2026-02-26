package es.tatai.accounting.back.application.configuration.exception_handler;

import es.tatai.accounting.back.application.exception.ResourceNotFoundByConverterException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ResourceNotFoundByConverterExceptionHandler {

	@ExceptionHandler(ResourceNotFoundByConverterException.class)
	public ResponseEntity<Void> resourceNotFoundByConverterException(ResourceNotFoundByConverterException exception) {
		return ResponseEntity.notFound().build();
	}

}
