package es.tatai.accounting.back.infrastructure.entity;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

import java.math.BigDecimal;

public class TransactionEntityBuilder extends Builder<TransactionEntity> {

	@Override
	public TransactionEntity build(int seed) {
		return new TransactionEntity()
			.setId(FakeUuid.uuid(seed))
			.setDate(FakeClock.date(seed))
			.setText("::text-" + seed + "::")
			.setAmount(BigDecimal.valueOf(10.00))
			.setMerchantId(FakeUuid.uuid(seed + 1))
			.setPlaceId(FakeUuid.uuid(seed + 2))
			.setProductId(FakeUuid.uuid(seed + 3))
			.setCategoryId(FakeUuid.uuid(seed + 4))
			.setHash("::hash-" + seed + "::")
			.setCreatedAt(FakeClock.dateTime(seed));
	}

}
