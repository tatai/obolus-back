package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.domain.model.Account;

public class CatalogAccountResponseMapper {

	public CatalogAccountResponse map(Account account) {
		return new CatalogAccountResponse(account.id(), account.name());
	}

}
