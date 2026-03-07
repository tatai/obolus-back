package es.tatai.accounting.back.application.controller.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class PredictedCategoryResponseTest {

	@Test
	void given_values_then_return_them() {
		PredictedCategoryResponse response = new PredictedCategoryResponse("::label::", BigDecimal.valueOf(0.75));

		assertEquals("::label::", response.label());
		assertEquals(BigDecimal.valueOf(0.75), response.confidence());
	}

}
