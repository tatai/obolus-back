package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;

import java.math.BigDecimal;

public class CategoryLabelPredictionBuilder extends Builder<CategoryLabelPrediction> {

	@Override
	public CategoryLabelPrediction build(int seed) {
		return new CategoryLabelPrediction(
			"::label-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}
