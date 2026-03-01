package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.model.Category;
import es.tatai.accounting.back.infrastructure.entity.CategoryEntity;
import es.tatai.accounting.back.infrastructure.entity.CategoryGroupEntity;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CategoryMapper {

	private final CategoryGroupMapper categoryGroupMapper;

	public Category map(CategoryEntity categoryEntity, CategoryGroupEntity categoryGroupEntity) {
		return new Category(
			categoryEntity.getId(),
			categoryEntity.getName(),
			categoryEntity.getLabel(),
			this.categoryGroupMapper.map(categoryGroupEntity),
			categoryEntity.getCreatedAt()
		);
	}

}

