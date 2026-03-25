package es.tatai.obolus.back.application.controller.category;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import es.tatai.obolus.back.application.controller.category_group.CategoryGroupResponse;

import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CategoryResponse(
	@JsonProperty("id") UUID id,
	@JsonProperty("name") String name,
	@JsonProperty("group") CategoryGroupResponse group,
	@JsonProperty("expense") boolean expense
) {

}

