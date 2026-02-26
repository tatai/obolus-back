package es.tatai.accounting.back.application.controller.account;

import es.tatai.accounting.back.Builder;

public class AccountCreateRequestBuilder extends Builder<AccountCreateRequest> {

	@Override
	public AccountCreateRequest build(int seed) {
		return new AccountCreateRequest().setName("::name-" + seed + "::");
	}

}

