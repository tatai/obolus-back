package es.tatai.accounting.back.application.controller.category;

import es.tatai.accounting.back.Builder;

public class CategoryListResponseBuilder extends Builder<CategoryListResponse> {

	@Override
	public CategoryListResponse build(int seed) {
		return new CategoryListResponse(
			new CategoryResponseBuilder().buildList(seed)
		);
	}

}

