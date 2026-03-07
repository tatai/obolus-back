package es.tatai.accounting.back.application.controller.merchant;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

public class MerchantResponseBuilder extends Builder<MerchantResponse> {

	@Override
	public MerchantResponse build(int seed) {
		return new MerchantResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			"::label-" + seed + "::",
			FakeClock.dateTime(seed)
		);
	}

}
