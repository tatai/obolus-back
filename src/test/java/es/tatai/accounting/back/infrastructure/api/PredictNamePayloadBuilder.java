package es.tatai.accounting.back.infrastructure.api;

import es.tatai.accounting.back.Builder;

public class PredictNamePayloadBuilder extends Builder<PredictNamePayload> {

	@Override
	public PredictNamePayload build(int seed) {
		return new PredictNamePayload(
			"::text-" + seed + "::"
		);
	}

}

