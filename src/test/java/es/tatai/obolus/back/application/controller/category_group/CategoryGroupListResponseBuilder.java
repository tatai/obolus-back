package es.tatai.obolus.back.application.controller.category_group;

import es.tatai.obolus.back.Builder;

public class CategoryGroupListResponseBuilder extends Builder<CategoryGroupListResponse> {

	@Override
	public CategoryGroupListResponse build(int seed) {
		return new CategoryGroupListResponse(
			new CategoryGroupResponseBuilder().buildList(seed)
		);
	}

}

