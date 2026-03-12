package es.tatai.obolus.back.application.controller.catalog;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class CatalogCategoryGroupResponseBuilder extends Builder<CatalogCategoryGroupResponse> {

	@Override
	public CatalogCategoryGroupResponse build(int seed) {
		return new CatalogCategoryGroupResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::"
		);
	}

}
