package es.tatai.obolus.back.application.controller.catalog;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class CatalogAccountResponseBuilder extends Builder<CatalogAccountResponse> {

	@Override
	public CatalogAccountResponse build(int seed) {
		return new CatalogAccountResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::"
		);
	}

}
