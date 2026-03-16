package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

import java.math.BigDecimal;

public class NamePredictionBuilder extends Builder<NamePrediction> {

	@Override
	public NamePrediction build(int seed) {
		return new NamePrediction(
			FakeUuid.uuid(seed),
			"::label-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}
