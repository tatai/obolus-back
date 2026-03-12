package es.tatai.obolus.back.application.controller.catalog;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class CatalogMerchantResponseBuilder extends Builder<CatalogMerchantResponse> {

	@Override
	public CatalogMerchantResponse build(int seed) {
		return new CatalogMerchantResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::"
		);
	}

}
