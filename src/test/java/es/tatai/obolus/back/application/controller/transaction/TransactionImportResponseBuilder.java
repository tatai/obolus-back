package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;

public class TransactionImportResponseBuilder extends Builder<TransactionImportResponse> {

	@Override
	public TransactionImportResponse build(int seed) {
		return new TransactionImportResponse(
			new TransactionDraftResponseBuilder().buildList(seed)
		);
	}

}

