package es.tatai.obolus.back.application.configuration.properties;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class TrainingProperties {

	@NotNull(message = "Max names repetitions is mandatory")
	private Integer maxNamesRepetitions;

	@NotNull(message = "Max categories repetitions is mandatory")
	private Integer maxCategoriesRepetitions;

}
