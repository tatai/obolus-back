package es.tatai.obolus.back.application.controller.category;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.application.request.CategoryGroupOnRequest;
import es.tatai.obolus.back.domain.model.CategoryGroupBuilder;

public class CategoryUpdateRequestBuilder extends Builder<CategoryUpdateRequest> {

	@Override
	public CategoryUpdateRequest build(int seed) {
		return new CategoryUpdateRequest()
			.setName("::name-" + seed + "::")
			.setCategoryGroup(CategoryGroupOnRequest.available(new CategoryGroupBuilder().build(seed)))
			.setExpense(seed % 2 == 0);
	}

}
