package es.tatai.accounting.back.domain.service.transaction_extractor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class DateExtractorTest {

	@Test
	void given_value_then_parse_value() {
		DateExtractor dateExtractor = new DateExtractor(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

		Optional<LocalDate> date = dateExtractor.extract("2026-02-01 12:34:56");

		assertEquals(Optional.of(LocalDate.of(2026, 2, 1)), date);
	}

	@Test
	void given_value_when_it_is_not_parseable_then_return_empty() {
		DateExtractor dateExtractor = new DateExtractor(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

		Optional<LocalDate> date = dateExtractor.extract("::invalid-date::");

		assertEquals(Optional.empty(), date);
	}

}