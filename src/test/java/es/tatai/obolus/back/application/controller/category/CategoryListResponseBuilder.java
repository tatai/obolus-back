package es.tatai.obolus.back.application.controller.category;

import es.tatai.obolus.back.Builder;

public class CategoryListResponseBuilder extends Builder<CategoryListResponse> {

	@Override
	public CategoryListResponse build(int seed) {
		return new CategoryListResponse(
			new CategoryResponseBuilder().buildList(seed)
		);
	}

}

