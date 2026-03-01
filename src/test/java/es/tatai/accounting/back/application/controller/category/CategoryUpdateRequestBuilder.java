package es.tatai.accounting.back.application.controller.category;

import es.tatai.accounting.back.Builder;

public class CategoryUpdateRequestBuilder extends Builder<CategoryUpdateRequest> {

	@Override
	public CategoryUpdateRequest build(int seed) {
		return new CategoryUpdateRequest().setName("::name-" + seed + "::");
	}

}

