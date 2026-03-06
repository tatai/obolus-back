package es.tatai.accounting.back.infrastructure.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class PredictCategoryResponseTest {

	@Test
	void given_values_then_return_them() {
		PredictCategoryResponse response = new PredictCategoryResponse(
			new CategoryPredictionResponseBuilder().buildList(5)
		);

		assertEquals(new CategoryPredictionResponseBuilder().buildList(5), response.categories());
	}

}

