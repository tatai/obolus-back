package es.tatai.accounting.back.infrastructure.entity;

import es.tatai.accounting.back.Builder;

public class ProjectFileConfigurationEntityBuilder extends Builder<ProjectFileConfigurationEntity> {

	@Override
	public ProjectFileConfigurationEntity build(int seed) {
		return new ProjectFileConfigurationEntity(
			seed,
			seed + 100,
			seed + 200,
			seed + 300,
			"::date-format-" + seed + "::",
			(char)('A' + (seed % 26))
		);
	}

}
