package es.tatai.obolus.back.application.controller.category_group;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class CategoryGroupResponseBuilder extends Builder<CategoryGroupResponse> {

	@Override
	public CategoryGroupResponse build(int seed) {
		return new CategoryGroupResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::"
		);
	}

}

