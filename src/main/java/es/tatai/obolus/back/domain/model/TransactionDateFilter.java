package es.tatai.obolus.back.domain.model;

import java.time.LocalDate;
import java.util.Optional;

public record TransactionDateFilter(Optional<LocalDate> fromDate, Optional<LocalDate> toDate) {}
