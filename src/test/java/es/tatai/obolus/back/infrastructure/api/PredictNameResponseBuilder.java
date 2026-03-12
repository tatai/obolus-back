package es.tatai.obolus.back.infrastructure.api;

import es.tatai.obolus.back.Builder;

public class PredictNameResponseBuilder extends Builder<PredictNameResponse> {

	@Override
	public PredictNameResponse build(int seed) {
		return new PredictNameResponse(
			new NamePredictionResponseBuilder().buildList(seed),
			new PlacePredictionResponseBuilder().buildList(seed)
		);
	}

}

