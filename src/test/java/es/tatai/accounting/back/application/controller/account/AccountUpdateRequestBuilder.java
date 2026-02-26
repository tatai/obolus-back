package es.tatai.accounting.back.application.controller.account;

import es.tatai.accounting.back.Builder;

public class AccountUpdateRequestBuilder extends Builder<AccountUpdateRequest> {

	@Override
	public AccountUpdateRequest build(int seed) {
		return new AccountUpdateRequest().setName("::name-" + seed + "::");
	}

}

