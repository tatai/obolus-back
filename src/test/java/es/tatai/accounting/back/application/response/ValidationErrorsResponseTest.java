package es.tatai.accounting.back.application.response;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ValidationErrorsResponseTest {

	@Test
	void given_values_then_return_them() {
		ValidationErrorsResponse response = new ValidationErrorsResponse(
			new ValidationErrorBuilder().buildList(4)
		);

		assertEquals(new ValidationErrorBuilder().buildList(4), response.errors());
	}

}
