package es.tatai.accounting.back.infrastructure.api;

import es.tatai.accounting.back.Builder;

import java.math.BigDecimal;

public class PlacePredictionBuilder extends Builder<PlacePrediction> {

	@Override
	public PlacePrediction build(int seed) {
		return new PlacePrediction(
			"::label-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}


