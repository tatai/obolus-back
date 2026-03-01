package es.tatai.accounting.back.application.controller.category;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.application.controller.category_group.CategoryGroupResponseBuilder;

public class CategoryResponseBuilder extends Builder<CategoryResponse> {

	@Override
	public CategoryResponse build(int seed) {
		return new CategoryResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			new CategoryGroupResponseBuilder().build(seed)
		);
	}

}

