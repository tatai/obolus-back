package es.tatai.accounting.back.application.controller.product;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeUuid;

public class ProductCreateRequestBuilder extends Builder<ProductCreateRequest> {

	@Override
	public ProductCreateRequest build(int seed) {
		return new ProductCreateRequest()
			.setName("::name-" + seed + "::")
			.setAccountId(FakeUuid.uuid(100 + seed));
	}

}

