package es.tatai.accounting.back.application.controller.account;

import es.tatai.accounting.back.Builder;

public class AccountListResponseBuilder extends Builder<AccountListResponse> {

	@Override
	public AccountListResponse build(int seed) {
		return new AccountListResponse(
			new AccountResponseBuilder().buildList(seed)
		);
	}
}

