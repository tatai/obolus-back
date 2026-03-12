package es.tatai.obolus.back.application.controller.catalog;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class CatalogCategoryResponseBuilder extends Builder<CatalogCategoryResponse> {

	@Override
	public CatalogCategoryResponse build(int seed) {
		return new CatalogCategoryResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			new CatalogCategoryGroupResponse(FakeUuid.uuid(seed), "::name-" + seed + "::")
		);
	}

}
