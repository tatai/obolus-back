package es.tatai.obolus.back.application.controller.product;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class ProductUpdateRequestBuilder extends Builder<ProductUpdateRequest> {

	@Override
	public ProductUpdateRequest build(int seed) {
		return new ProductUpdateRequest().setName("::name-" + seed + "::").setAccountId(FakeUuid.uuid(seed));
	}

}

