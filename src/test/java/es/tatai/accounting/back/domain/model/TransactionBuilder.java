package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;

import java.math.BigDecimal;

public class TransactionBuilder extends Builder<Transaction> {

	@Override
	public Transaction build(int seed) {
		return new Transaction(
			FakeClock.date(seed),
			"::text-" + seed + "::",
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}

