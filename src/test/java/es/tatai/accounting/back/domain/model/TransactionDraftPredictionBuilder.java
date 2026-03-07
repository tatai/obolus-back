package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;

import java.math.BigDecimal;
import java.util.Optional;

public class TransactionDraftPredictionBuilder extends Builder<TransactionDraftPrediction> {

	@Override
	public TransactionDraftPrediction build(int seed) {
		return new TransactionDraftPrediction(
			Optional.of(FakeClock.date(seed)),
			Optional.of("::text-" + seed + "::"),
			Optional.of(BigDecimal.valueOf(seed / 100.0)),
			new NamePredictionResultBuilder().build(seed),
			new CategoryPredictionBuilder().buildList(seed)
		);
	}

}
