package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;

import java.math.BigDecimal;

public class PredictedNameResponseBuilder extends Builder<PredictedNameResponse> {

	@Override
	public PredictedNameResponse build(int seed) {
		return new PredictedNameResponse(
			"::label-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}
