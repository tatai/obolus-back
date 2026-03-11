package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.domain.model.Product;

public class CatalogProductResponseMapper {

	public CatalogProductResponse map(Product product) {
		return new CatalogProductResponse(
			product.id(),
			product.name(),
			new CatalogAccountResponse(product.account().id(), product.account().name())
		);
	}

}
