package es.tatai.accounting.back.application.controller.category_group;

import es.tatai.accounting.back.Builder;

public class CategoryGroupUpdateRequestBuilder extends Builder<CategoryGroupUpdateRequest> {

	@Override
	public CategoryGroupUpdateRequest build(int seed) {
		return new CategoryGroupUpdateRequest().setName("::name-" + seed + "::");
	}

}

