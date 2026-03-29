package es.tatai.obolus.back.domain.model;

import java.math.BigDecimal;

public record CategoryMonthlyTotal(Category category, int year, int month, BigDecimal total) {
}
