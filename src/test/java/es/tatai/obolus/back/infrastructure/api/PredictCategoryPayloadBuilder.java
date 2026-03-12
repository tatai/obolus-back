package es.tatai.obolus.back.infrastructure.api;

import es.tatai.obolus.back.Builder;

public class PredictCategoryPayloadBuilder extends Builder<PredictCategoryPayload> {

	@Override
	public PredictCategoryPayload build(int seed) {
		return new PredictCategoryPayload(
			"::name-label-" + seed + "::"
		);
	}

}

