package es.tatai.obolus.back.application.controller.product;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class ProductFileConfigurationResponseBuilder extends Builder<ProductFileConfigurationResponse> {

	@Override
	public ProductFileConfigurationResponse build(int seed) {
		return new ProductFileConfigurationResponse(
			FakeUuid.uuid(seed),
			"::file-type-" + seed + "::",
			new ProjectFileConfigurationResponseBuilder().build(seed)
		);
	}

}
