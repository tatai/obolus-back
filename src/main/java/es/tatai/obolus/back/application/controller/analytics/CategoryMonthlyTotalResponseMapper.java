package es.tatai.obolus.back.application.controller.analytics;

import es.tatai.obolus.back.domain.model.CategoryGroup;
import es.tatai.obolus.back.domain.model.CategoryMonthlyTotal;

public class CategoryMonthlyTotalResponseMapper {

	public CategoryMonthlyTotalResponse map(CategoryMonthlyTotal total) {
		CategoryGroup group = total.category().categoryGroup();
		CategoryMonthlyTotalCategoryGroupResponse groupResponse = new CategoryMonthlyTotalCategoryGroupResponse(
			group.id(),
			group.name()
		);
		CategoryMonthlyTotalCategoryResponse categoryResponse = new CategoryMonthlyTotalCategoryResponse(
			total.category().id(),
			total.category().name(),
			groupResponse,
			total.category().expense()
		);
		return new CategoryMonthlyTotalResponse(categoryResponse, total.year(), total.month(), total.total());
	}

}
