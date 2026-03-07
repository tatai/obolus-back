package es.tatai.accounting.back.application.controller.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class PredictedNameResultResponseTest {

	@Test
	void given_values_then_return_them() {
		PredictedNameResultResponse response = new PredictedNameResultResponse(
			new PredictedNameResponseBuilder().buildList(4),
			new PredictedPlaceResponseBuilder().buildList(7)
		);

		assertEquals(new PredictedNameResponseBuilder().buildList(4), response.names());
		assertEquals(new PredictedPlaceResponseBuilder().buildList(7), response.places());
	}

}
