package es.tatai.accounting.back.application.controller.product;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProductListResponse(@JsonProperty("products") List<ProductResponse> products) {

}

