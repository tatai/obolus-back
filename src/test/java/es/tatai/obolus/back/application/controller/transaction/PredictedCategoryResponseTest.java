package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class PredictedCategoryResponseTest {

	@Test
	void given_values_then_return_them() {
		PredictedCategoryResponse response = new PredictedCategoryResponse(FakeUuid.uuid(9), BigDecimal.valueOf(0.75));

		assertEquals(FakeUuid.uuid(9), response.id());
		assertEquals(BigDecimal.valueOf(0.75), response.confidence());
	}

}
