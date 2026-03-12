package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;

public class PredictedNameResultResponseBuilder extends Builder<PredictedNameResultResponse> {

	@Override
	public PredictedNameResultResponse build(int seed) {
		return new PredictedNameResultResponse(
			new PredictedNameResponseBuilder().buildList(seed),
			new PredictedPlaceResponseBuilder().buildList(seed)
		);
	}

}
