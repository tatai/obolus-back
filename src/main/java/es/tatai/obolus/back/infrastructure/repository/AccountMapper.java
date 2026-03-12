package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.domain.model.Account;
import es.tatai.obolus.back.infrastructure.entity.AccountEntity;

public class AccountMapper {

	public Account map(AccountEntity entity) {
		return new Account(entity.getId(), entity.getName(), entity.getCreatedAt());
	}

}
