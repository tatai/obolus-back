package es.tatai.accounting.back.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class NamePredictionResultTest {

	@Test
	void given_values_then_return_them() {
		NamePredictionResult result = new NamePredictionResult(
			new NamePredictionBuilder().buildList(4),
			new PlacePredictionBuilder().buildList(7)
		);

		assertEquals(new NamePredictionBuilder().buildList(4), result.names());
		assertEquals(new PlacePredictionBuilder().buildList(7), result.places());
	}

}
