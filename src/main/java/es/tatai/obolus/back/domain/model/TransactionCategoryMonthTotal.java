package es.tatai.obolus.back.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

public record TransactionCategoryMonthTotal(UUID categoryId, int year, int month, BigDecimal total) {
}
