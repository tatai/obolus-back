package es.tatai.obolus.back.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public record TransactionCreateInput(
	LocalDate date,
	String text,
	BigDecimal amount,
	UUID merchantId,
	Optional<UUID> placeId,
	UUID productId,
	UUID categoryId,
	Optional<String> comment
) {
}
