package es.tatai.obolus.back.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class PlaceLabelPredictionTest {

	@Test
	void given_values_then_return_them() {
		PlaceLabelPrediction prediction = new PlaceLabelPrediction("::label::", BigDecimal.valueOf(0.63));

		assertEquals("::label::", prediction.label());
		assertEquals(BigDecimal.valueOf(0.63), prediction.confidence());
	}

}
