package es.tatai.obolus.back.application.controller.category;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.application.request.CategoryGroupOnRequest;
import es.tatai.obolus.back.domain.model.CategoryGroupBuilder;

public class CategoryCreateRequestBuilder extends Builder<CategoryCreateRequest> {

	@Override
	public CategoryCreateRequest build(int seed) {
		return new CategoryCreateRequest()
			.setName("::name-" + seed + "::")
			.setCategoryGroup(CategoryGroupOnRequest.available(new CategoryGroupBuilder().build(100 + seed)));
	}

}
