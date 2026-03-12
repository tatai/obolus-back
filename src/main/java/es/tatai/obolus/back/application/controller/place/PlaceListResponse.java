package es.tatai.obolus.back.application.controller.place;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PlaceListResponse(@JsonProperty("places") List<PlaceResponse> places) {

}
