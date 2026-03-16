package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;

import java.math.BigDecimal;

public class NameLabelPredictionBuilder extends Builder<NameLabelPrediction> {

	@Override
	public NameLabelPrediction build(int seed) {
		return new NameLabelPrediction(
			"::label-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}
