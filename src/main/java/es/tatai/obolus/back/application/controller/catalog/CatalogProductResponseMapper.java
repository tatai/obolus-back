package es.tatai.obolus.back.application.controller.catalog;

import es.tatai.obolus.back.domain.model.Product;

public class CatalogProductResponseMapper {

	public CatalogProductResponse map(Product product) {
		return new CatalogProductResponse(
			product.id(),
			product.name(),
			new CatalogAccountResponse(product.account().id(), product.account().name())
		);
	}

}
