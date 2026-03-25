package es.tatai.obolus.back.domain.service.transaction_extractor;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DateExtractorTest {

	private final DateExtractor dateExtractor = new DateExtractor();

	@Test
	void given_iso_format_date_then_parse_value() {
		Optional<LocalDate> date = dateExtractor.extract("2026-03-15");

		assertEquals(Optional.of(LocalDate.of(2026, 3, 15)), date);
	}

	@Test
	void given_european_format_date_with_padding_then_parse_value() {
		Optional<LocalDate> date = dateExtractor.extract("05/11/2024");

		assertEquals(Optional.of(LocalDate.of(2024, 11, 5)), date);
	}

	@Test
	void given_european_format_date_without_padding_then_parse_value() {
		Optional<LocalDate> date = dateExtractor.extract("7/4/2023");

		assertEquals(Optional.of(LocalDate.of(2023, 4, 7)), date);
	}

	@Test
	void given_american_format_date_then_parse_value() {
		Optional<LocalDate> date = dateExtractor.extract("3/25/2024");

		assertEquals(Optional.of(LocalDate.of(2024, 3, 25)), date);
	}

	@Test
	void given_european_short_year_format_date_then_parse_value() {
		Optional<LocalDate> date = dateExtractor.extract("9/8/25");

		assertEquals(Optional.of(LocalDate.of(2025, 8, 9)), date);
	}

	@Test
	void given_american_short_year_format_date_then_parse_value() {
		Optional<LocalDate> date = dateExtractor.extract("6/30/22");

		assertEquals(Optional.of(LocalDate.of(2022, 6, 30)), date);
	}

	@Test
	void given_unparseable_value_then_return_empty() {
		Optional<LocalDate> date = dateExtractor.extract("::invalid-date::");

		assertEquals(Optional.empty(), date);
	}

}
