package es.tatai.accounting.back.infrastructure.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ProjectFileConfigurationEntity(
	@JsonProperty("startRow") int startRow,
	@JsonProperty("dateColumn") int dateColumn,
	@JsonProperty("textColumn") int textColumn,
	@JsonProperty("amountColumn") int amountColumn,
	@JsonProperty("dateFormat") String dateFormat,
	@JsonProperty("separator") char separator
) {
}
