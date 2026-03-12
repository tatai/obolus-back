package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class TransactionImportRequestBuilder extends Builder<TransactionImportRequest> {

	@Override
	public TransactionImportRequest build(int seed) {
		return new TransactionImportRequest()
			.setProductId(FakeUuid.uuid(seed))
			.setFile("::file-" + seed + "::");
	}

}

