package es.tatai.obolus.back.application.controller.category_group;

import es.tatai.obolus.back.Builder;

public class CategoryGroupUpdateRequestBuilder extends Builder<CategoryGroupUpdateRequest> {

	@Override
	public CategoryGroupUpdateRequest build(int seed) {
		return new CategoryGroupUpdateRequest().setName("::name-" + seed + "::");
	}

}

