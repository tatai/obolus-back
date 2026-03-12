package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;

import java.math.BigDecimal;

public class PredictedPlaceResponseBuilder extends Builder<PredictedPlaceResponse> {

	@Override
	public PredictedPlaceResponse build(int seed) {
		return new PredictedPlaceResponse(
			"::label-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}
