package es.tatai.accounting.back.application.controller.category_group;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeUuid;

public class CategoryGroupResponseBuilder extends Builder<CategoryGroupResponse> {

	@Override
	public CategoryGroupResponse build(int seed) {
		return new CategoryGroupResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::"
		);
	}

}

