package es.tatai.accounting.back.infrastructure.api;

import es.tatai.accounting.back.Builder;

public class PredictNameResponseBuilder extends Builder<PredictNameResponse> {

	@Override
	public PredictNameResponse build(int seed) {
		return new PredictNameResponse(
			new NamePredictionBuilder().buildList(seed),
			new PlacePredictionBuilder().buildList(seed)
		);
	}

}

