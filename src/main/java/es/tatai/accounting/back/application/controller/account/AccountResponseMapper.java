package es.tatai.accounting.back.application.controller.account;

import es.tatai.accounting.back.domain.model.Account;

public class AccountResponseMapper {

	public AccountResponse map(Account account) {
		return new AccountResponse(account.id(), account.name());
	}

}

