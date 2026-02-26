package es.tatai.accounting.back.application.configuration.exception_handler;

import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ResourceNotAvailableExceptionHandlerTest {

	@InjectMocks
	private ResourceNotAvailableExceptionHandler exceptionHandler;

	@Test
	void given_exception_then_return_not_found_response() {
		ResponseEntity<Void> response = this.exceptionHandler.handleResourceNotAvailableException(
			new ResourceNotAvailableException("::message::")
		);

		assertEquals(404, response.getStatusCode().value());
	}

}