package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

import java.math.BigDecimal;
import java.util.Optional;

public class TransactionResponseBuilder extends Builder<TransactionResponse> {

	@Override
	public TransactionResponse build(int seed) {
		return new TransactionResponse(
			FakeUuid.uuid(seed),
			FakeClock.date(seed),
			"::text-" + seed + "::",
			BigDecimal.valueOf(10.00),
			FakeUuid.uuid(seed + 1),
			Optional.of(FakeUuid.uuid(seed + 2)),
			FakeUuid.uuid(seed + 3),
			FakeUuid.uuid(seed + 4),
			"::hash-" + seed + "::",
			FakeClock.dateTime(seed)
		);
	}

}
