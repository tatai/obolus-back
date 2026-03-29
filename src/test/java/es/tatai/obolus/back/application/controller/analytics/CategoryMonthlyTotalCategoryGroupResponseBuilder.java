package es.tatai.obolus.back.application.controller.analytics;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class CategoryMonthlyTotalCategoryGroupResponseBuilder extends Builder<CategoryMonthlyTotalCategoryGroupResponse> {

	@Override
	public CategoryMonthlyTotalCategoryGroupResponse build(int seed) {
		return new CategoryMonthlyTotalCategoryGroupResponse(
			FakeUuid.uuid(seed),
			"::group-name-" + seed + "::"
		);
	}

}
