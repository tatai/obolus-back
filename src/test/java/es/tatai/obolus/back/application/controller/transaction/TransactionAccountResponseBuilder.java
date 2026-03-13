package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class TransactionAccountResponseBuilder extends Builder<TransactionAccountResponse> {

	@Override
	public TransactionAccountResponse build(int seed) {
		return new TransactionAccountResponse(FakeUuid.uuid(seed), "::account-name-" + seed + "::");
	}

}
