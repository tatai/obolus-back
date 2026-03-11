package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeUuid;

public class CatalogPlaceResponseBuilder extends Builder<CatalogPlaceResponse> {

	@Override
	public CatalogPlaceResponse build(int seed) {
		return new CatalogPlaceResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::"
		);
	}

}
