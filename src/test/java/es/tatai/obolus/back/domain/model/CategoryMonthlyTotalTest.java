package es.tatai.obolus.back.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryMonthlyTotalTest {

	@Test
	void given_values_then_return_them() {
		Category category = new CategoryBuilder().build(5);
		CategoryMonthlyTotal total = new CategoryMonthlyTotal(category, 2024, 8, BigDecimal.valueOf(350.00));

		assertEquals(category, total.category());
		assertEquals(2024, total.year());
		assertEquals(8, total.month());
		assertEquals(BigDecimal.valueOf(350.00), total.total());
	}

}
