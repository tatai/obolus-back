package es.tatai.accounting.back.infrastructure.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryPredictionResponseTest {

	@Test
	void given_values_then_return_them() {
		CategoryPredictionResponse prediction = new CategoryPredictionResponse("::label::", BigDecimal.valueOf(0.75));

		assertEquals("::label::", prediction.label());
		assertEquals(BigDecimal.valueOf(0.75), prediction.confidence());
	}

}


