package es.tatai.obolus.back.application.controller.analytics;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryMonthlyTotalResponseTest {

	@Test
	void given_values_then_return_them() {
		CategoryMonthlyTotalCategoryResponse category = new CategoryMonthlyTotalCategoryResponseBuilder().build(7);
		CategoryMonthlyTotalResponse response = new CategoryMonthlyTotalResponse(
			category,
			2023,
			11,
			BigDecimal.valueOf(475.00)
		);

		assertEquals(category, response.category());
		assertEquals(2023, response.year());
		assertEquals(11, response.month());
		assertEquals(BigDecimal.valueOf(475.00), response.total());
	}

}
