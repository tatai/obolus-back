package es.tatai.accounting.back.application.controller.transaction;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDate;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record TransactionResponse(
	@JsonProperty("date") LocalDate date,
	@JsonProperty("text") String text,
	@JsonProperty("amount") BigDecimal amount
) {

}

