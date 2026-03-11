package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.domain.model.Merchant;

public class CatalogMerchantResponseMapper {

	public CatalogMerchantResponse map(Merchant merchant) {
		return new CatalogMerchantResponse(merchant.id(), merchant.name());
	}

}
