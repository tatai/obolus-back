package es.tatai.obolus.back.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public record TransactionFilter(
	Optional<LocalDate> fromDate,
	Optional<LocalDate> toDate,
	Optional<String> description,
	Optional<BigDecimal> minAmount,
	Optional<BigDecimal> maxAmount,
	Optional<List<UUID>> merchantIds,
	Optional<List<UUID>> placeIds,
	Optional<List<UUID>> categoryIds,
	Optional<List<UUID>> productIds,
	Optional<String> comment
) {
}
