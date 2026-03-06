package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.Builder;

public class NamePredictionResultBuilder extends Builder<NamePredictionResult> {

	@Override
	public NamePredictionResult build(int seed) {
		return new NamePredictionResult(
			new NamePredictionBuilder().buildList(seed),
			new PlacePredictionBuilder().buildList(seed)
		);
	}

}
