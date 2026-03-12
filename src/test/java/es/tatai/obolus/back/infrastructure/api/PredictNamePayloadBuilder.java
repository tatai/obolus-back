package es.tatai.obolus.back.infrastructure.api;

import es.tatai.obolus.back.Builder;

public class PredictNamePayloadBuilder extends Builder<PredictNamePayload> {

	@Override
	public PredictNamePayload build(int seed) {
		return new PredictNamePayload(
			"::text-" + seed + "::"
		);
	}

}

