package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.Builder;

import java.math.BigDecimal;

public class CategoryPredictionBuilder extends Builder<CategoryPrediction> {

	@Override
	public CategoryPrediction build(int seed) {
		return new CategoryPrediction(
			"::label-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}
