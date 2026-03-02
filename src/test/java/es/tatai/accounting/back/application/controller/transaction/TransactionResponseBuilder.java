package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;

import java.math.BigDecimal;

public class TransactionResponseBuilder extends Builder<TransactionResponse> {

	@Override
	public TransactionResponse build(int seed) {
		return new TransactionResponse(
			FakeClock.date(seed),
			"::text-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}

