package es.tatai.accounting.back.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

public record TransactionDraft(Optional<LocalDate> date, Optional<String> text, Optional<BigDecimal> amount) {

}

