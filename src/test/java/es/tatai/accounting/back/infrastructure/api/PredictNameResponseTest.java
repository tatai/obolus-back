package es.tatai.accounting.back.infrastructure.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class PredictNameResponseTest {

	@Test
	void given_values_then_return_them() {
		PredictNameResponse response = new PredictNameResponse(
			new NamePredictionResponseBuilder().buildList(5),
			new PlacePredictionResponseBuilder().buildList(3)
		);

		assertEquals(new NamePredictionResponseBuilder().buildList(5), response.names());
		assertEquals(new PlacePredictionResponseBuilder().buildList(3), response.places());
	}

}

