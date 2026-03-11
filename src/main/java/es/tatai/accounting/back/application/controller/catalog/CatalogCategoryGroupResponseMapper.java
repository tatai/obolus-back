package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.domain.model.CategoryGroup;

public class CatalogCategoryGroupResponseMapper {

	public CatalogCategoryGroupResponse map(CategoryGroup categoryGroup) {
		return new CatalogCategoryGroupResponse(categoryGroup.id(), categoryGroup.name());
	}

}
