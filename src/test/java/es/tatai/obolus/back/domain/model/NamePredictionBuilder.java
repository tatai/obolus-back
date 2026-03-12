package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;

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
