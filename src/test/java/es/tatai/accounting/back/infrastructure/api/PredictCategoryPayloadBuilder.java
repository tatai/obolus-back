package es.tatai.accounting.back.infrastructure.api;

import es.tatai.accounting.back.Builder;

public class PredictCategoryPayloadBuilder extends Builder<PredictCategoryPayload> {

	@Override
	public PredictCategoryPayload build(int seed) {
		return new PredictCategoryPayload(
			"::name-label-" + seed + "::"
		);
	}

}

