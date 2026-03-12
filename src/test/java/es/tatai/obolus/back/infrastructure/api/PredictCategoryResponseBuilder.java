package es.tatai.obolus.back.infrastructure.api;

import es.tatai.obolus.back.Builder;

public class PredictCategoryResponseBuilder extends Builder<PredictCategoryResponse> {

	@Override
	public PredictCategoryResponse build(int seed) {
		return new PredictCategoryResponse(
			new CategoryPredictionResponseBuilder().buildList(seed)
		);
	}

}

