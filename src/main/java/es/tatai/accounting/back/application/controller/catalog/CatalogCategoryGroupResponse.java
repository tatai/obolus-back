package es.tatai.accounting.back.application.controller.catalog;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CatalogCategoryGroupResponse(@JsonProperty("id") UUID id, @JsonProperty("name") String name) {

}
