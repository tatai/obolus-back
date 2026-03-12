package es.tatai.obolus.back.application.controller.catalog;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class CatalogProductResponseBuilder extends Builder<CatalogProductResponse> {

	@Override
	public CatalogProductResponse build(int seed) {
		return new CatalogProductResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			new CatalogAccountResponse(FakeUuid.uuid(seed), "::name-" + seed + "::")
		);
	}

}
