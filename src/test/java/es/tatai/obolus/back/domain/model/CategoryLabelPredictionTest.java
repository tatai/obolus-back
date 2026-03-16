package es.tatai.obolus.back.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryLabelPredictionTest {

	@Test
	void given_values_then_return_them() {
		CategoryLabelPrediction prediction = new CategoryLabelPrediction("::label::", BigDecimal.valueOf(0.47));

		assertEquals("::label::", prediction.label());
		assertEquals(BigDecimal.valueOf(0.47), prediction.confidence());
	}

}
