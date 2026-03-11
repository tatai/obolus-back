package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeUuid;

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
