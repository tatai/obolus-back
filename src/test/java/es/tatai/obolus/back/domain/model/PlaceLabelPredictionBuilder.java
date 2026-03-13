package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;

import java.math.BigDecimal;

public class PlaceLabelPredictionBuilder extends Builder<PlaceLabelPrediction> {

	@Override
	public PlaceLabelPrediction build(int seed) {
		return new PlaceLabelPrediction(
			"::label-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}
