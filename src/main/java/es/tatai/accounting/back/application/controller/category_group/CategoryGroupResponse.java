package es.tatai.accounting.back.application.controller.category_group;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CategoryGroupResponse(@JsonProperty("id") UUID id, @JsonProperty("name") String name) {

}

