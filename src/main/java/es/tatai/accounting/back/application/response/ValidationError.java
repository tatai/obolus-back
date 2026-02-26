package es.tatai.accounting.back.application.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record ValidationError(@JsonProperty("key") String key, @JsonProperty("codes") List<String> codes) {

}
