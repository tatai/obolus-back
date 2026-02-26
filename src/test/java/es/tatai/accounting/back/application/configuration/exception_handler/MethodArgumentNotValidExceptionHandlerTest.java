package es.tatai.accounting.back.application.configuration.exception_handler;

import es.tatai.accounting.back.application.response.ValidationError;
import es.tatai.accounting.back.application.response.ValidationErrorsResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MethodArgumentNotValidExceptionHandlerTest {

	@InjectMocks
	private MethodArgumentNotValidExceptionHandler exceptionHandler;

	@Mock
	private BindingResult bindingResult;

	@Test
	void given_exception_then_extract_field_errors() {
		this.exceptionHandler.handleMethodArgumentNotValidException(new MethodArgumentNotValidException(
			null,
			bindingResult
		));

		verify(this.bindingResult).getFieldErrors();
	}

	@Test
	void given_exception_when_has_field_errors_then_create_response() {
		when(this.bindingResult.getFieldErrors())
			.thenReturn(Arrays.asList(
				new FieldError("", "::key-1::", "::error-1-1::"),
				new FieldError("", "::key-1::", "::error-1-2::"),
				new FieldError("", "::key-2::", "::error-2-1::"),
				new FieldError("", "::key-2::", "::error-2-2::"),
				new FieldError("", "::key-1::", "::error-1-3::")
			));

		ResponseEntity<ValidationErrorsResponse> response =
			this.exceptionHandler.handleMethodArgumentNotValidException(
				new MethodArgumentNotValidException(
					null,
					bindingResult
				));

		assertEquals(400, response.getStatusCode().value());
		assertEquals(
			new ValidationErrorsResponse(Arrays.asList(
				new ValidationError("::key-2::", Arrays.asList("::error-2-1::", "::error-2-2::")),
				new ValidationError("::key-1::", Arrays.asList("::error-1-1::", "::error-1-2::", "::error-1-3::"))
			)),
			response.getBody()
		);
	}

}