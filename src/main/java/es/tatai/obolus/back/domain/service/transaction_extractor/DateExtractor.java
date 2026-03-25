package es.tatai.obolus.back.domain.service.transaction_extractor;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

public class DateExtractor {

	private static final List<DateTimeFormatter> FORMATTERS = List.of(
		DateTimeFormatter.ofPattern("yyyy-MM-dd"),
		DateTimeFormatter.ofPattern("d/M/yyyy"),
		DateTimeFormatter.ofPattern("M/d/yyyy"),
		DateTimeFormatter.ofPattern("d/M/yy"),
		DateTimeFormatter.ofPattern("M/d/yy")
	);

	public Optional<LocalDate> extract(String value) {
		for(DateTimeFormatter formatter : FORMATTERS) {
			try {
				return Optional.of(LocalDate.parse(value, formatter));
			} catch(DateTimeParseException ignored) {
			}
		}
		return Optional.empty();
	}

}
