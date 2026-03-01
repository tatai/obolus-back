package es.tatai.accounting.back.application.controller.category_group;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CategoryGroupListResponse(@JsonProperty("categoryGroups") List<CategoryGroupResponse> categoryGroups) {

}

