package es.tatai.obolus.back.application.controller.account;

import es.tatai.obolus.back.Builder;

public class AccountCreateRequestBuilder extends Builder<AccountCreateRequest> {

	@Override
	public AccountCreateRequest build(int seed) {
		return new AccountCreateRequest().setName("::name-" + seed + "::");
	}

}

