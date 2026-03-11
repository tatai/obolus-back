package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeUuid;

public class CatalogCategoryGroupResponseBuilder extends Builder<CatalogCategoryGroupResponse> {

	@Override
	public CatalogCategoryGroupResponse build(int seed) {
		return new CatalogCategoryGroupResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::"
		);
	}

}
