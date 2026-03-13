package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class PlacePredictionTest {

	@Test
	void given_values_then_return_them() {
		PlacePrediction prediction = new PlacePrediction(FakeUuid.uuid(5), "::label::", BigDecimal.valueOf(0.75));

		assertEquals(FakeUuid.uuid(5), prediction.id());
		assertEquals("::label::", prediction.label());
		assertEquals(BigDecimal.valueOf(0.75), prediction.confidence());
	}

}
