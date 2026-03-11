package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeUuid;

public class CatalogMerchantResponseBuilder extends Builder<CatalogMerchantResponse> {

	@Override
	public CatalogMerchantResponse build(int seed) {
		return new CatalogMerchantResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::"
		);
	}

}
