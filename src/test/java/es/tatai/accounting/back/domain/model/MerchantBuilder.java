package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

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
