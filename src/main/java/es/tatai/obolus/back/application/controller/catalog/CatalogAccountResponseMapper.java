package es.tatai.obolus.back.application.controller.catalog;

import es.tatai.obolus.back.domain.model.Account;

public class CatalogAccountResponseMapper {

	public CatalogAccountResponse map(Account account) {
		return new CatalogAccountResponse(account.id(), account.name());
	}

}
