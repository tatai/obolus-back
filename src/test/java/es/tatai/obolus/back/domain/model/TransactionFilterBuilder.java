package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class TransactionFilterBuilder extends Builder<TransactionFilter> {

	@Override
	public TransactionFilter build(int seed) {
		return new TransactionFilter(
			Optional.of(FakeClock.date(seed)),
			Optional.of(FakeClock.date(seed + 100)),
			Optional.of("::description-" + seed + "::"),
			Optional.of(BigDecimal.valueOf(seed / 100.0)),
			Optional.of(BigDecimal.valueOf(100 + seed / 100.0)),
			Optional.of(List.of(FakeUuid.uuid(seed), FakeUuid.uuid(seed + 1))),
			Optional.of(List.of(FakeUuid.uuid(seed + 2), FakeUuid.uuid(seed + 3))),
			Optional.of(List.of(FakeUuid.uuid(seed + 4), FakeUuid.uuid(seed + 5))),
			Optional.of(List.of(FakeUuid.uuid(seed + 6), FakeUuid.uuid(seed + 7))),
			Optional.of("::comment-" + seed + "::")
		);
	}

}
