package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;

import java.util.Optional;

public class TransactionDateFilterBuilder extends Builder<TransactionDateFilter> {

	@Override
	public TransactionDateFilter build(int seed) {
		return new TransactionDateFilter(
			Optional.of(FakeClock.date(seed)),
			Optional.of(FakeClock.date(seed + 100))
		);
	}

}
