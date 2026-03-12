package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;

import java.math.BigDecimal;

public class PredictedCategoryResponseBuilder extends Builder<PredictedCategoryResponse> {

	@Override
	public PredictedCategoryResponse build(int seed) {
		return new PredictedCategoryResponse(
			"::label-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}
