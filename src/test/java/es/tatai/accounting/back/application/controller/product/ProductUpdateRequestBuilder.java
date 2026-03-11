package es.tatai.accounting.back.application.controller.product;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeUuid;

public class ProductUpdateRequestBuilder extends Builder<ProductUpdateRequest> {

	@Override
	public ProductUpdateRequest build(int seed) {
		return new ProductUpdateRequest().setName("::name-" + seed + "::").setAccountId(FakeUuid.uuid(seed));
	}

}

