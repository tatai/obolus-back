package es.tatai.accounting.back.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Transaction(LocalDate date, String text, BigDecimal amount) {

}

