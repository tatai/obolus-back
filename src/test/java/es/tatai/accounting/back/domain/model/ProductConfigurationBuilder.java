package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeUuid;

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
