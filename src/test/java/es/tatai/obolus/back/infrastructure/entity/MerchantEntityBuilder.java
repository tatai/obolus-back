package es.tatai.obolus.back.infrastructure.entity;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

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
