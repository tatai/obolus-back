package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;

import java.math.BigDecimal;

public class CategoryMonthlyTotalBuilder extends Builder<CategoryMonthlyTotal> {

	@Override
	public CategoryMonthlyTotal build(int seed) {
		return new CategoryMonthlyTotal(
			new CategoryBuilder().build(seed),
			2020 + seed,
			(seed % 12) + 1,
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}
