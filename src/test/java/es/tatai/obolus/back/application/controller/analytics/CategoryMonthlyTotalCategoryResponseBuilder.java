package es.tatai.obolus.back.application.controller.analytics;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class CategoryMonthlyTotalCategoryResponseBuilder extends Builder<CategoryMonthlyTotalCategoryResponse> {

	@Override
	public CategoryMonthlyTotalCategoryResponse build(int seed) {
		return new CategoryMonthlyTotalCategoryResponse(
			FakeUuid.uuid(seed),
			"::category-name-" + seed + "::",
			new CategoryMonthlyTotalCategoryGroupResponseBuilder().build(seed),
			seed % 2 == 0
		);
	}

}
