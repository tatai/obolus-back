package es.tatai.obolus.back.application.controller.merchant;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

public class MerchantResponseBuilder extends Builder<MerchantResponse> {

	@Override
	public MerchantResponse build(int seed) {
		return new MerchantResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			FakeClock.dateTime(seed)
		);
	}

}
