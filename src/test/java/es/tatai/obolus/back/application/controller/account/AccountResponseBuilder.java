package es.tatai.obolus.back.application.controller.account;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class AccountResponseBuilder extends Builder<AccountResponse> {

	@Override
	public AccountResponse build(int seed) {
		return new AccountResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::"
		);
	}

}
