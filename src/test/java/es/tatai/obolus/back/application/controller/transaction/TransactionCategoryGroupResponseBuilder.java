package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class TransactionCategoryGroupResponseBuilder extends Builder<TransactionCategoryGroupResponse> {

	@Override
	public TransactionCategoryGroupResponse build(int seed) {
		return new TransactionCategoryGroupResponse(FakeUuid.uuid(seed), "::category-group-name-" + seed + "::");
	}

}
