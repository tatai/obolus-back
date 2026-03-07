package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.Builder;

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
