package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

import java.math.BigDecimal;

public class TransactionCreateRequestBuilder extends Builder<TransactionCreateRequest> {

	@Override
	public TransactionCreateRequest build(int seed) {
		return new TransactionCreateRequest()
			.setDate(FakeClock.date(seed))
			.setText("::text-" + seed + "::")
			.setAmount(BigDecimal.valueOf(10.00))
			.setMerchantId(FakeUuid.uuid(seed + 1))
			.setPlaceId(FakeUuid.uuid(seed + 2))
			.setProductId(FakeUuid.uuid(seed + 3))
			.setCategoryId(FakeUuid.uuid(seed + 4));
	}

}
