package es.tatai.obolus.back.application.controller.account;

import es.tatai.obolus.back.domain.model.Account;

public class AccountResponseMapper {

	public AccountResponse map(Account account) {
		return new AccountResponse(account.id(), account.name());
	}

}

