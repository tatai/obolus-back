package es.tatai.obolus.back.application.controller.product;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import es.tatai.obolus.back.application.controller.account.AccountResponse;

import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProductResponse(
	@JsonProperty("id") UUID id,
	@JsonProperty("name") String name,
	@JsonProperty("account") AccountResponse account
) {

}

