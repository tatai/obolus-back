package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

public class MerchantBuilder extends Builder<Merchant> {

	@Override
	public Merchant build(int seed) {
		return new Merchant(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			"::label-" + seed + "::",
			FakeClock.dateTime(seed)
		);
	}

}
