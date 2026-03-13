package es.tatai.obolus.back.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class NameLabelPredictionResultTest {

	@Test
	void given_values_then_return_them() {
		NameLabelPredictionResult result = new NameLabelPredictionResult(
			new NameLabelPredictionBuilder().buildList(3),
			new PlaceLabelPredictionBuilder().buildList(5)
		);

		assertEquals(new NameLabelPredictionBuilder().buildList(3), result.names());
		assertEquals(new PlaceLabelPredictionBuilder().buildList(5), result.places());
	}

}
