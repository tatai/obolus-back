package es.tatai.accounting.back.application.configuration.exception_handler;

import es.tatai.accounting.back.application.exception.ResourceNotFoundByConverterException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ResourceNotFoundByConverterExceptionHandlerTest {

	@InjectMocks
	private ResourceNotFoundByConverterExceptionHandler exceptionHandler;

	@Test
	void given_exception_then_return_response() {
		ResponseEntity<Void> response = this.exceptionHandler.resourceNotFoundByConverterException(new ResourceNotFoundByConverterException());

		assertEquals(404, response.getStatusCode().value());
	}

}