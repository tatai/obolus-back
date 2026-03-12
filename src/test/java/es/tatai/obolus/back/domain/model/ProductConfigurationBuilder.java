package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class ProductConfigurationBuilder extends Builder<ProductConfiguration> {

	@Override
	public ProductConfiguration build(int seed) {
		return new ProductConfiguration(
			FakeUuid.uuid(seed),
			"::file-type-" + seed + "::",
			new ProjectFileConfigurationBuilder().build(seed)
		);
	}

}
