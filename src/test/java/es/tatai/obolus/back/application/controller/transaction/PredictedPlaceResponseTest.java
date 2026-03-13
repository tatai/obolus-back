package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class PredictedPlaceResponseTest {

	@Test
	void given_values_then_return_them() {
		PredictedPlaceResponse response = new PredictedPlaceResponse(FakeUuid.uuid(6), BigDecimal.valueOf(0.75));

		assertEquals(FakeUuid.uuid(6), response.id());
		assertEquals(BigDecimal.valueOf(0.75), response.confidence());
	}

}
