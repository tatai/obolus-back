package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.model.Account;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity;

public class AccountMapper {

	public Account map(AccountEntity entity) {
		return new Account(entity.getId(), entity.getName(), entity.getCreatedAt());
	}

}
