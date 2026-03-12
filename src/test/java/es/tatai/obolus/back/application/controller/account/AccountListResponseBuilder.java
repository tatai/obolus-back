package es.tatai.obolus.back.application.controller.account;

import es.tatai.obolus.back.Builder;

public class AccountListResponseBuilder extends Builder<AccountListResponse> {

	@Override
	public AccountListResponse build(int seed) {
		return new AccountListResponse(
			new AccountResponseBuilder().buildList(seed)
		);
	}
}

