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
			BigDecimal.valueOf(seed / 100.0),
			FakeUuid.uuid(seed + 100),
			Optional.of(FakeUuid.uuid(seed + 200)),
			FakeUuid.uuid(seed + 300),
			FakeUuid.uuid(seed + 400),
			"::hash-" + seed + "::",
			FakeClock.dateTime(seed),
			Optional.of("::comment-" + seed + "::")
		);
	}

}
