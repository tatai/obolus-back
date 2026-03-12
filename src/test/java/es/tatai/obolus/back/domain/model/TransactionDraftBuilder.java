package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;

import java.math.BigDecimal;
import java.util.Optional;

public class TransactionDraftBuilder extends Builder<TransactionDraft> {

	@Override
	public TransactionDraft build(int seed) {
		return new TransactionDraft(
			Optional.of(FakeClock.date(seed)),
			Optional.of("::text-" + seed + "::"),
			Optional.of(BigDecimal.valueOf(seed / 100.0))
		);
	}

}

