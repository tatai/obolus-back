package es.tatai.accounting.back.infrastructure.api;

import es.tatai.accounting.back.Builder;

import java.math.BigDecimal;

public class NamePredictionBuilder extends Builder<NamePrediction> {

	@Override
	public NamePrediction build(int seed) {
		return new NamePrediction(
			"::label-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}


