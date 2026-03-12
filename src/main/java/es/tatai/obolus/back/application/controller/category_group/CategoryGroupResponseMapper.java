package es.tatai.obolus.back.application.controller.category_group;

import es.tatai.obolus.back.domain.model.CategoryGroup;

public class CategoryGroupResponseMapper {

	public CategoryGroupResponse map(CategoryGroup categoryGroup) {
		return new CategoryGroupResponse(categoryGroup.id(), categoryGroup.name());
	}

}

