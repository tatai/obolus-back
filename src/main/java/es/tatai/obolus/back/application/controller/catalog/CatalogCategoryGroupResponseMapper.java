package es.tatai.obolus.back.application.controller.catalog;

import es.tatai.obolus.back.domain.model.CategoryGroup;

public class CatalogCategoryGroupResponseMapper {

	public CatalogCategoryGroupResponse map(CategoryGroup categoryGroup) {
		return new CatalogCategoryGroupResponse(categoryGroup.id(), categoryGroup.name());
	}

}
