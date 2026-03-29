package es.tatai.obolus.back.application.controller.analytics;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryMonthlyTotalsResponseTest {

	@Test
	void given_values_then_return_them() {
		List<CategoryMonthlyTotalResponse> rows = new CategoryMonthlyTotalResponseBuilder().buildList(4);
		CategoryMonthlyTotalsResponse response = new CategoryMonthlyTotalsResponse(rows);

		assertEquals(rows, response.rows());
	}

}
