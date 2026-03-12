package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.domain.model.CategoryGroup;
import es.tatai.obolus.back.infrastructure.entity.CategoryGroupEntity;

public class CategoryGroupMapper {

	public CategoryGroup map(CategoryGroupEntity entity) {
		return new CategoryGroup(entity.getId(), entity.getName(), entity.getCreatedAt());
	}

}

