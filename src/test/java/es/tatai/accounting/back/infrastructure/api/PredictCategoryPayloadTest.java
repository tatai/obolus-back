package es.tatai.accounting.back.infrastructure.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class PredictCategoryPayloadTest {

	@Test
	void given_values_then_return_them() {
		PredictCategoryPayload payload = new PredictCategoryPayload("::name-label::");

		assertEquals("::name-label::", payload.nameLabel());
	}

}

