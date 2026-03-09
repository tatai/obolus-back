package es.tatai.accounting.back.application.controller.transaction;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_ABSENT)
public record TransactionResponse(
	@JsonProperty("id") UUID id,
	@JsonProperty("date") LocalDate date,
	@JsonProperty("text") String text,
	@JsonProperty("amount") BigDecimal amount,
	@JsonProperty("merchantId") UUID merchantId,
	@JsonProperty("placeId") Optional<UUID> placeId,
	@JsonProperty("productId") UUID productId,
	@JsonProperty("categoryId") UUID categoryId,
	@JsonProperty("hash") String hash,
	@JsonProperty("createdAt") LocalDateTime createdAt
) {
}
