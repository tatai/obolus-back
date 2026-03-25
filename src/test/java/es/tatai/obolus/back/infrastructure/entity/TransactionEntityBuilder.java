package es.tatai.obolus.back.infrastructure.entity;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

import java.math.BigDecimal;

public class TransactionEntityBuilder extends Builder<TransactionEntity> {

	@Override
	public TransactionEntity build(int seed) {
		return new TransactionEntity()
			.setId(FakeUuid.uuid(seed))
			.setDate(FakeClock.date(seed))
			.setText("::text-" + seed + "::")
			.setAmount(BigDecimal.valueOf(seed / 100.0))
			.setMerchantId(FakeUuid.uuid(seed + 100))
			.setPlaceId(FakeUuid.uuid(seed + 200))
			.setComment("::comment-" + seed + "::")
			.setProductId(FakeUuid.uuid(seed + 300))
			.setCategoryId(FakeUuid.uuid(seed + 400))
			.setHash("::hash-" + seed + "::")
			.setCreatedAt(FakeClock.dateTime(seed));
	}

}
