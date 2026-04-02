package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class TransactionProductResponseBuilder extends Builder<TransactionProductResponse> {

	@Override
	public TransactionProductResponse build(int seed) {
		return new TransactionProductResponse(
			FakeUuid.uuid(seed),
			"::product-name-" + seed + "::",
			new TransactionAccountResponseBuilder().build(seed)
		);
	}

}
