package es.tatai.accounting.back.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public record TransactionDraftPrediction(
	Optional<LocalDate> date,
	Optional<String> text,
	Optional<BigDecimal> amount,
	NamePredictionResult namePrediction,
	List<CategoryPrediction> categoryPredictions
) {
}
