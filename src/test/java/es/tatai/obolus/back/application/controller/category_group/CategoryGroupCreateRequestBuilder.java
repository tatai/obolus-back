package es.tatai.obolus.back.application.controller.category_group;

import es.tatai.obolus.back.Builder;

public class CategoryGroupCreateRequestBuilder extends Builder<CategoryGroupCreateRequest> {

	@Override
	public CategoryGroupCreateRequest build(int seed) {
		return new CategoryGroupCreateRequest().setName("::name-" + seed + "::");
	}

}

