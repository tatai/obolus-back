package es.tatai.obolus.back.application.controller.category;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CategoryListResponse(@JsonProperty("categories") List<CategoryResponse> categories) {

}

