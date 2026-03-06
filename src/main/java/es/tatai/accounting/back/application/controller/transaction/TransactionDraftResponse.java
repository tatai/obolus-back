package es.tatai.accounting.back.application.controller.transaction;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TransactionDraftResponse {

	@JsonProperty("date")
	private LocalDate date;

	@JsonProperty("text")
	private String text;

	@JsonProperty("amount")
	private BigDecimal amount;

}
