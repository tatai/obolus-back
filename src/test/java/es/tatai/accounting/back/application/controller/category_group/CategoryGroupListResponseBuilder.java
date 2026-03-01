package es.tatai.accounting.back.application.controller.category_group;

import es.tatai.accounting.back.Builder;

public class CategoryGroupListResponseBuilder extends Builder<CategoryGroupListResponse> {

	@Override
	public CategoryGroupListResponse build(int seed) {
		return new CategoryGroupListResponse(
			new CategoryGroupResponseBuilder().buildList(seed)
		);
	}

}

