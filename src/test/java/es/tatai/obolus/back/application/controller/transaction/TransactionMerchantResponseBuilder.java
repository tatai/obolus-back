package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class TransactionMerchantResponseBuilder extends Builder<TransactionMerchantResponse> {

	@Override
	public TransactionMerchantResponse build(int seed) {
		return new TransactionMerchantResponse(FakeUuid.uuid(seed), "::merchant-name-" + seed + "::");
	}

}
