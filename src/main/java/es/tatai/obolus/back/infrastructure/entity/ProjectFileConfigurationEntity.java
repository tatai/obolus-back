package es.tatai.obolus.back.infrastructure.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ProjectFileConfigurationEntity(
	@JsonProperty("startRow") int startRow,
	@JsonProperty("dateColumn") int dateColumn,
	@JsonProperty("textColumn") int textColumn,
	@JsonProperty("amountColumn") int amountColumn,
	@JsonProperty("separator") char separator,
	@JsonProperty("feeColumn") Integer feeColumn
) {
}
