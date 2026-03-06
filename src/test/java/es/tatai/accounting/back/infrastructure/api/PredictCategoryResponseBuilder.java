package es.tatai.accounting.back.infrastructure.api;

import es.tatai.accounting.back.Builder;

public class PredictCategoryResponseBuilder extends Builder<PredictCategoryResponse> {

	@Override
	public PredictCategoryResponse build(int seed) {
		return new PredictCategoryResponse(
			new CategoryPredictionResponseBuilder().buildList(seed)
		);
	}

}

