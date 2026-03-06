package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.Builder;

public class ProjectFileConfigurationBuilder extends Builder<ProjectFileConfiguration> {

	@Override
	public ProjectFileConfiguration build(int seed) {
		return new ProjectFileConfiguration(
			seed,
			seed + 100,
			seed + 200,
			seed + 300,
			"::date-format-" + seed + "::",
			(char)('A' + (seed % 26))
		);
	}

}

