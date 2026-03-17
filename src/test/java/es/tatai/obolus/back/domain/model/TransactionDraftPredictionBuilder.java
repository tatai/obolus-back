package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;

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
			new CategoryPredictionBuilder().buildList(seed),
			seed % 3 == 0
		);
	}

}
