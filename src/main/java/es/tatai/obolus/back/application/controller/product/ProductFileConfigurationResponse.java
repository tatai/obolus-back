package es.tatai.obolus.back.application.controller.product;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

public record ProductFileConfigurationResponse(
	@JsonProperty("productId") UUID productId,
	@JsonProperty("type") String type,
	@JsonProperty("configuration") ProjectFileConfigurationResponse configuration
) {
}
