package es.tatai.accounting.back.application.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ValidationErrorsResponse(@JsonProperty("errors") List<ValidationError> errors) {

}
