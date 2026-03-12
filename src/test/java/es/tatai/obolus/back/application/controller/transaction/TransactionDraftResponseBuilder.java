package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;

import java.math.BigDecimal;

public class TransactionDraftResponseBuilder extends Builder<TransactionDraftResponse> {

	@Override
	public TransactionDraftResponse build(int seed) {
		return new TransactionDraftResponse()
			.setDate(FakeClock.date(seed))
			.setText("::text-" + seed + "::")
			.setAmount(BigDecimal.valueOf(seed / 100.0))
			.setNamePrediction(new PredictedNameResultResponseBuilder().build(seed))
			.setCategoryPredictions(new PredictedCategoryResponseBuilder().buildList(seed));
	}

}
