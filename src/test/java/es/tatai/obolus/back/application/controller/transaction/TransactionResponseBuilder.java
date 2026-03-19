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
			BigDecimal.valueOf(seed / 100.0),
			new TransactionMerchantResponseBuilder().build(seed),
			Optional.of(new TransactionPlaceResponseBuilder().build(seed)),
			new TransactionProductResponseBuilder().build(seed),
			new TransactionCategoryResponseBuilder().build(seed),
			Optional.of("::comment-" + seed + "::")
		);
	}

}
