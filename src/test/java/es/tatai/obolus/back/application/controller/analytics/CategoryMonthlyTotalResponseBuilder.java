package es.tatai.obolus.back.application.controller.analytics;

import es.tatai.obolus.back.Builder;

import java.math.BigDecimal;

public class CategoryMonthlyTotalResponseBuilder extends Builder<CategoryMonthlyTotalResponse> {

	@Override
	public CategoryMonthlyTotalResponse build(int seed) {
		return new CategoryMonthlyTotalResponse(
			new CategoryMonthlyTotalCategoryResponseBuilder().build(seed),
			2020 + seed,
			(seed % 12) + 1,
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}
