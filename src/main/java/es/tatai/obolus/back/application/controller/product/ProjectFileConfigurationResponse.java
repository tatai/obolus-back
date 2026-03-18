package es.tatai.obolus.back.application.controller.product;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ProjectFileConfigurationResponse(
	@JsonProperty("startRow") int startRow,
	@JsonProperty("dateColumn") int dateColumn,
	@JsonProperty("textColumn") int textColumn,
	@JsonProperty("amountColumn") int amountColumn,
	@JsonProperty("dateFormat") String dateFormat,
	@JsonProperty("separator") char separator
) {
}
