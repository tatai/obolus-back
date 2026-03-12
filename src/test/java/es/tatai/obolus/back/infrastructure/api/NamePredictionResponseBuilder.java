package es.tatai.obolus.back.infrastructure.api;

import es.tatai.obolus.back.Builder;

import java.math.BigDecimal;

public class NamePredictionResponseBuilder extends Builder<NamePredictionResponse> {

	@Override
	public NamePredictionResponse build(int seed) {
		return new NamePredictionResponse(
			"::label-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}


