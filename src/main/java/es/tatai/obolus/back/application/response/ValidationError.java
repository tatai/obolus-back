package es.tatai.obolus.back.application.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record ValidationError(@JsonProperty("key") String key, @JsonProperty("codes") List<String> codes) {

}
