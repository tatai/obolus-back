package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;

public class NamePredictionResultBuilder extends Builder<NamePredictionResult> {

	@Override
	public NamePredictionResult build(int seed) {
		return new NamePredictionResult(
			new NamePredictionBuilder().buildList(seed),
			new PlacePredictionBuilder().buildList(seed)
		);
	}

}
