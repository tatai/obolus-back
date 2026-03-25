package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.domain.model.Category;
import es.tatai.obolus.back.domain.model.CategoryGroup;
import es.tatai.obolus.back.infrastructure.entity.CategoryEntity;
import es.tatai.obolus.back.infrastructure.entity.CategoryGroupEntity;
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
			categoryEntity.isExpense(),
			categoryEntity.getCreatedAt()
		);
	}

	public Category map(CategoryEntity categoryEntity, CategoryGroup categoryGroup) {
		return new Category(
			categoryEntity.getId(),
			categoryEntity.getName(),
			categoryEntity.getLabel(),
			categoryGroup,
			categoryEntity.isExpense(),
			categoryEntity.getCreatedAt()
		);
	}

}

