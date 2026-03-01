package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.model.CategoryGroup;
import es.tatai.accounting.back.infrastructure.entity.CategoryGroupEntity;

public class CategoryGroupMapper {

	public CategoryGroup map(CategoryGroupEntity entity) {
		return new CategoryGroup(entity.getId(), entity.getName(), entity.getCreatedAt());
	}

}

