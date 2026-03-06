package es.tatai.accounting.back.infrastructure.api;

import es.tatai.accounting.back.Builder;

import java.math.BigDecimal;

public class CategoryPredictionResponseBuilder extends Builder<CategoryPredictionResponse> {

	@Override
	public CategoryPredictionResponse build(int seed) {
		return new CategoryPredictionResponse(
			"::label-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}


