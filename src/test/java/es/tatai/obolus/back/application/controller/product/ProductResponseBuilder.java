package es.tatai.obolus.back.application.controller.product;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.application.controller.account.AccountResponseBuilder;

public class ProductResponseBuilder extends Builder<ProductResponse> {

	@Override
	public ProductResponse build(int seed) {
		return new ProductResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			new AccountResponseBuilder().build(seed)
		);
	}

}

