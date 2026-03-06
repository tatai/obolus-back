package es.tatai.accounting.back.domain.service.transaction_extractor;

import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;

@RequiredArgsConstructor
public class DateExtractor {

	private final DateTimeFormatter dateTimeFormatter;

	public Optional<LocalDate> extract(String value) {
		try {
			return Optional.of(LocalDate.parse(value, this.dateTimeFormatter));
		} catch(DateTimeParseException e) {
			return Optional.empty();
		}

	}
}
