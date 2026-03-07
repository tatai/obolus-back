package es.tatai.accounting.back.infrastructure.entity;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

public class MerchantEntityBuilder extends Builder<MerchantEntity> {

	@Override
	public MerchantEntity build(int seed) {
		return new MerchantEntity()
			.setId(FakeUuid.uuid(seed))
			.setName("::name-" + seed + "::")
			.setLabel("::label-" + seed + "::")
			.setCreatedAt(FakeClock.dateTime(seed));
	}

}
