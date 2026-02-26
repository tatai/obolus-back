package es.tatai.accounting.back.application.configuration.exception_handler;

import es.tatai.accounting.back.application.response.ValidationError;
import es.tatai.accounting.back.application.response.ValidationErrorsResponse;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class MethodArgumentNotValidExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ValidationErrorsResponse> handleMethodArgumentNotValidException(
		MethodArgumentNotValidException exception
	) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ValidationErrorsResponse(
			exception.getBindingResult().getFieldErrors()
				.stream()
				.collect(Collectors.groupingBy(
					FieldError::getField,
					Collectors.mapping(
						DefaultMessageSourceResolvable::getDefaultMessage,
						Collectors.toList()
					)
				))
				.entrySet()
				.stream()
				.map(entry -> new ValidationError(entry.getKey(), entry.getValue()))
				.toList()
		));
	}

}
