package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class TransactionCategoryResponseBuilder extends Builder<TransactionCategoryResponse> {

	@Override
	public TransactionCategoryResponse build(int seed) {
		return new TransactionCategoryResponse(
			FakeUuid.uuid(seed),
			"::category-name-" + seed + "::",
			new TransactionCategoryGroupResponseBuilder().build(seed)
		);
	}

}
