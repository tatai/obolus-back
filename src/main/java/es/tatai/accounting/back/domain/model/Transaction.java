package es.tatai.accounting.back.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public record Transaction(
	UUID id,
	LocalDate date,
	String text,
	BigDecimal amount,
	UUID merchantId,
	Optional<UUID> placeId,
	UUID productId,
	UUID categoryId,
	String hash,
	LocalDateTime createdAt
) {
}
