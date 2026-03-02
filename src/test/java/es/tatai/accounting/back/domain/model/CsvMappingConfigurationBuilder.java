package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.Builder;

public class CsvMappingConfigurationBuilder extends Builder<CsvMappingConfiguration> {

	@Override
	public CsvMappingConfiguration build(int seed) {
		return new CsvMappingConfiguration(
			seed,
			seed + 100,
			"yyyy-MM-dd",
			seed + 200,
			seed + 300,
			';'
		);
	}

}



