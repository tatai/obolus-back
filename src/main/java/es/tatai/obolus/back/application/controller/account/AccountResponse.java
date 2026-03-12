package es.tatai.obolus.back.application.controller.account;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record AccountResponse(@JsonProperty("id") UUID id, @JsonProperty("name") String name) {

}
