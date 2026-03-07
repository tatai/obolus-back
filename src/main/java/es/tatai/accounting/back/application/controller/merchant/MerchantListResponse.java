package es.tatai.accounting.back.application.controller.merchant;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record MerchantListResponse(@JsonProperty("merchants") List<MerchantResponse> merchants) {

}
