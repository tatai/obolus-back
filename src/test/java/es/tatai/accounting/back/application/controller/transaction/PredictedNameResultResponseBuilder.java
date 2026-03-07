package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.Builder;

public class PredictedNameResultResponseBuilder extends Builder<PredictedNameResultResponse> {

	@Override
	public PredictedNameResultResponse build(int seed) {
		return new PredictedNameResultResponse(
			new PredictedNameResponseBuilder().buildList(seed),
			new PredictedPlaceResponseBuilder().buildList(seed)
		);
	}

}
