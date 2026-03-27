package es.tatai.obolus.back.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

public record TransactionFilter(Optional<LocalDate> fromDate, Optional<LocalDate> toDate, Optional<String> description, Optional<BigDecimal> minAmount, Optional<BigDecimal> maxAmount) {}
