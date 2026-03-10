package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeUuid;

public class CatalogAccountResponseBuilder extends Builder<CatalogAccountResponse> {

	@Override
	public CatalogAccountResponse build(int seed) {
		return new CatalogAccountResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::"
		);
	}

}
