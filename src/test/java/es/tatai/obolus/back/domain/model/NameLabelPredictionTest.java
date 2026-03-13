package es.tatai.obolus.back.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class NameLabelPredictionTest {

	@Test
	void given_values_then_return_them() {
		NameLabelPrediction prediction = new NameLabelPrediction("::label::", BigDecimal.valueOf(0.82));

		assertEquals("::label::", prediction.label());
		assertEquals(BigDecimal.valueOf(0.82), prediction.confidence());
	}

}
