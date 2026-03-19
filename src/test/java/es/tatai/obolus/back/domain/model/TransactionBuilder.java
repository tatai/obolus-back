package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

import java.math.BigDecimal;
import java.util.Optional;

public class TransactionBuilder extends Builder<Transaction> {

	@Override
	public Transaction build(int seed) {
		return new Transaction(
			FakeUuid.uuid(seed),
			FakeClock.date(seed),
			"::text-" + seed + "::",
			BigDecimal.valueOf(10.00),
			FakeUuid.uuid(seed + 1),
			Optional.of(FakeUuid.uuid(seed + 2)),
			FakeUuid.uuid(seed + 3),
			FakeUuid.uuid(seed + 4),
			"::hash-" + seed + "::",
			FakeClock.dateTime(seed),
			Optional.of("::comment-" + seed + "::")
		);
	}

}
