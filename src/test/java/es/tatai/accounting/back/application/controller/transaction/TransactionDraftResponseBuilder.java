package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;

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
