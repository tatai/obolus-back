package es.tatai.accounting.back.application.controller.account;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeUuid;

public class AccountResponseBuilder extends Builder<AccountResponse> {

	@Override
	public AccountResponse build(int seed) {
		return new AccountResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::"
		);
	}

}
