package es.tatai.accounting.back.application.controller.product;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.application.controller.account.AccountResponseBuilder;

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

