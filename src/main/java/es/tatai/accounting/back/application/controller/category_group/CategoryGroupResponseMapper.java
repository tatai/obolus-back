package es.tatai.accounting.back.application.controller.category_group;

import es.tatai.accounting.back.domain.model.CategoryGroup;

public class CategoryGroupResponseMapper {

	public CategoryGroupResponse map(CategoryGroup categoryGroup) {
		return new CategoryGroupResponse(categoryGroup.id(), categoryGroup.name());
	}

}

