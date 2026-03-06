package es.tatai.accounting.back.application.configuration.exception_handler;

import es.tatai.accounting.back.domain.exception.InvalidTabularDataException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class InvalidTabularDataExceptionHandlerTest {

	@InjectMocks
	private InvalidTabularDataExceptionHandler exceptionHandler;

	@Test
	void given_exception_then_return_bad_request_response() {
		ResponseEntity<Void> response = this.exceptionHandler.handleInvalidTabularDataException(
			new InvalidTabularDataException("::message::")
		);

		assertEquals(400, response.getStatusCode().value());
	}

}

