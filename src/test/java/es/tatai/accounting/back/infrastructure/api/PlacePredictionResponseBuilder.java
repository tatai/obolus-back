package es.tatai.accounting.back.infrastructure.api;

import es.tatai.accounting.back.Builder;

import java.math.BigDecimal;

public class PlacePredictionResponseBuilder extends Builder<PlacePredictionResponse> {

	@Override
	public PlacePredictionResponse build(int seed) {
		return new PlacePredictionResponse(
			"::label-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}


