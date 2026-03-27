package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;

import java.math.BigDecimal;
import java.util.Optional;

public class TransactionFilterBuilder extends Builder<TransactionFilter> {

	@Override
	public TransactionFilter build(int seed) {
		return new TransactionFilter(
			Optional.of(FakeClock.date(seed)),
			Optional.of(FakeClock.date(seed + 100)),
			Optional.of("::description-" + seed + "::"),
			Optional.of(BigDecimal.valueOf(seed / 100.0)),
			Optional.of(BigDecimal.valueOf(100 + seed / 100.0))
		);
	}

}
