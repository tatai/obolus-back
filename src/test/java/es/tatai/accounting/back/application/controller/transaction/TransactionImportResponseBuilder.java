package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.Builder;

public class TransactionImportResponseBuilder extends Builder<TransactionImportResponse> {

	@Override
	public TransactionImportResponse build(int seed) {
		return new TransactionImportResponse(
			new TransactionDraftResponseBuilder().buildList(seed)
		);
	}

}

