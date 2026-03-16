package es.tatai.obolus.back.application.configuration.exception_handler;

import es.tatai.obolus.back.infrastructure.exception.ApiRequestException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ApiRequestExceptionHandlerTest {

	@InjectMocks
	private ApiRequestExceptionHandler exceptionHandler;

	@Test
	void given_api_request_exception_then_return_internal_server_error_response() {
		ResponseEntity<Void> response = this.exceptionHandler.handleApiRequestException(
			new ApiRequestException("::message::", new RuntimeException())
		);

		assertEquals(500, response.getStatusCode().value());
	}

}
