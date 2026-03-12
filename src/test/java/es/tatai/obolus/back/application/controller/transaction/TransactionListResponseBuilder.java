package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;

public class TransactionListResponseBuilder extends Builder<TransactionListResponse> {

	@Override
	public TransactionListResponse build(int seed) {
		return new TransactionListResponse(
			new TransactionResponseBuilder().buildList(seed),
			seed,
			seed + 100,
			seed + 200
		);
	}

}

