package es.tatai.obolus.back.application.controller.category;

import es.tatai.obolus.back.application.controller.category_group.CategoryGroupResponseMapper;
import es.tatai.obolus.back.domain.model.Category;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CategoryResponseMapper {

	private final CategoryGroupResponseMapper categoryGroupResponseMapper;

	public CategoryResponse map(Category category) {
		return new CategoryResponse(
			category.id(),
			category.name(),
			this.categoryGroupResponseMapper.map(category.categoryGroup()),
			category.expense()
		);
	}

}

