package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeUuid;

public class TransactionImportRequestBuilder extends Builder<TransactionImportRequest> {

	@Override
	public TransactionImportRequest build(int seed) {
		return new TransactionImportRequest()
			.setProductId(FakeUuid.uuid(seed))
			.setFile("::file-" + seed + "::");
	}

}

