package es.tatai.obolus.back.application.controller.product;

import es.tatai.obolus.back.Builder;

public class ProjectFileConfigurationResponseBuilder extends Builder<ProjectFileConfigurationResponse> {

	@Override
	public ProjectFileConfigurationResponse build(int seed) {
		return new ProjectFileConfigurationResponse(
			seed,
			seed + 100,
			seed + 200,
			seed + 300,
			"::date-format-" + seed + "::",
			(char) ('A' + (seed % 26))
		);
	}

}
