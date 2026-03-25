package es.tatai.obolus.back.application.controller.category;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.application.controller.category_group.CategoryGroupResponseBuilder;

public class CategoryResponseBuilder extends Builder<CategoryResponse> {

	@Override
	public CategoryResponse build(int seed) {
		return new CategoryResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			new CategoryGroupResponseBuilder().build(seed),
			seed % 2 == 0
		);
	}

}

