package es.tatai.obolus.back.application.controller.catalog;

import es.tatai.obolus.back.domain.model.Merchant;

public class CatalogMerchantResponseMapper {

	public CatalogMerchantResponse map(Merchant merchant) {
		return new CatalogMerchantResponse(merchant.id(), merchant.name());
	}

}
