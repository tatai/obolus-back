package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.domain.model.Category;

public class CatalogCategoryResponseMapper {

	public CatalogCategoryResponse map(Category category) {
		return new CatalogCategoryResponse(
			category.id(),
			category.name(),
			new CatalogCategoryGroupResponse(category.categoryGroup().id(), category.categoryGroup().name())
		);
	}

}
