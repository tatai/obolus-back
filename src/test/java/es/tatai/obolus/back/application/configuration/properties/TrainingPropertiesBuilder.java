package es.tatai.obolus.back.application.configuration.properties;

import es.tatai.obolus.back.Builder;

public class TrainingPropertiesBuilder extends Builder<TrainingProperties> {

	@Override
	public TrainingProperties build(int seed) {
		return new TrainingProperties()
			.setMaxNamesRepetitions(seed)
			.setMaxCategoriesRepetitions(seed + 100);
	}

}
