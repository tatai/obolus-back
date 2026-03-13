package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class TransactionPlaceResponseBuilder extends Builder<TransactionPlaceResponse> {

	@Override
	public TransactionPlaceResponse build(int seed) {
		return new TransactionPlaceResponse(FakeUuid.uuid(seed), "::place-name-" + seed + "::");
	}

}
