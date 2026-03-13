package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

import java.math.BigDecimal;

public class PlacePredictionBuilder extends Builder<PlacePrediction> {

	@Override
	public PlacePrediction build(int seed) {
		return new PlacePrediction(
			FakeUuid.uuid(seed),
			"::label-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}
