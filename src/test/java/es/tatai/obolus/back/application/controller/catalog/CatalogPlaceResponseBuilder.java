package es.tatai.obolus.back.application.controller.catalog;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class CatalogPlaceResponseBuilder extends Builder<CatalogPlaceResponse> {

	@Override
	public CatalogPlaceResponse build(int seed) {
		return new CatalogPlaceResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::"
		);
	}

}
