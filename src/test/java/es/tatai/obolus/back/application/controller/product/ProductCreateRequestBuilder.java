package es.tatai.obolus.back.application.controller.product;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class ProductCreateRequestBuilder extends Builder<ProductCreateRequest> {

	@Override
	public ProductCreateRequest build(int seed) {
		return new ProductCreateRequest()
			.setName("::name-" + seed + "::")
			.setAccountId(FakeUuid.uuid(100 + seed));
	}

}

