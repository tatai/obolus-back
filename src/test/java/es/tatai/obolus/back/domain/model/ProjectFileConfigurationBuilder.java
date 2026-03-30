package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;

import java.util.Optional;

public class ProjectFileConfigurationBuilder extends Builder<ProjectFileConfiguration> {

	@Override
	public ProjectFileConfiguration build(int seed) {
		return new ProjectFileConfiguration(
			seed,
			seed + 100,
			seed + 200,
			seed + 300,
			(char)('A' + (seed % 26)),
			Optional.empty()
		);
	}

}

