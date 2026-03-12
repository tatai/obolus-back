package es.tatai.obolus.back.application.controller.catalog;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CatalogCategoryGroupsResponse(@JsonProperty("categoryGroups") List<CatalogCategoryGroupResponse> categoryGroups) {

}
