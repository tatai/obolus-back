package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.Builder;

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
