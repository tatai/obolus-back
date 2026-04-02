package es.tatai.obolus.back.domain.service.transaction_extractor;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class DateExtractorTest {

	@Nested
	class AutoDetect {

		private DateExtractor dateExtractor;

		@BeforeEach
		void setUp() {
			this.dateExtractor = DateExtractor.autoDetect();
		}

		@Test
		void given_iso_format_date_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2026, 3, 15)), this.dateExtractor.extract("2026-03-15"));
		}

		@Test
		void given_european_format_date_with_padding_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2024, 11, 5)), this.dateExtractor.extract("05/11/2024"));
		}

		@Test
		void given_european_format_date_without_padding_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2023, 4, 7)), this.dateExtractor.extract("7/4/2023"));
		}

		@Test
		void given_european_short_year_format_date_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2025, 8, 9)), this.dateExtractor.extract("9/8/25"));
		}

		@Test
		void given_american_format_date_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2024, 3, 25)), this.dateExtractor.extract("3/25/2024"));
		}

		@Test
		void given_american_short_year_format_date_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2022, 6, 30)), this.dateExtractor.extract("6/30/22"));
		}

		@Test
		void given_ambiguous_date_then_prefer_european_format() {
			assertEquals(Optional.of(LocalDate.of(2021, 9, 3)), this.dateExtractor.extract("3/9/2021"));
		}

		@Test
		void given_iso_format_datetime_then_parse_date_part() {
			assertEquals(Optional.of(LocalDate.of(2026, 2, 10)), this.dateExtractor.extract("2026-02-10 18:36:57"));
		}

		@Test
		void given_iso_format_datetime_with_single_digit_hour_then_parse_date_part() {
			assertEquals(Optional.of(LocalDate.of(2026, 3, 1)), this.dateExtractor.extract("2026-03-01 4:56:17"));
		}

		@Test
		void given_named_month_english_format_date_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2025, 8, 15)), this.dateExtractor.extract("15 Aug 2025"));
		}

		@Test
		void given_named_month_spanish_format_date_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2026, 2, 23)), this.dateExtractor.extract("23 feb 2026"));
		}

		@Test
		void given_named_month_spanish_locale_only_abbreviation_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2024, 8, 5)), this.dateExtractor.extract("5 ago 2024"));
		}

		@Test
		void given_unparseable_value_then_return_empty() {
			assertEquals(Optional.empty(), this.dateExtractor.extract("::invalid-date::"));
		}

	}

	@Nested
	class European {

		private DateExtractor dateExtractor;

		@BeforeEach
		void setUp() {
			this.dateExtractor = DateExtractor.european();
		}

		@Test
		void given_iso_format_date_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2024, 7, 12)), this.dateExtractor.extract("2024-07-12"));
		}

		@Test
		void given_european_format_date_with_padding_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2023, 11, 5)), this.dateExtractor.extract("05/11/2023"));
		}

		@Test
		void given_european_format_date_without_padding_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2022, 3, 14)), this.dateExtractor.extract("14/3/2022"));
		}

		@Test
		void given_european_short_year_format_date_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2024, 9, 7)), this.dateExtractor.extract("7/9/24"));
		}

		@Test
		void given_iso_format_datetime_then_parse_date_part() {
			assertEquals(Optional.of(LocalDate.of(2025, 6, 3)), this.dateExtractor.extract("2025-06-03 09:14:22"));
		}

		@Test
		void given_iso_format_datetime_with_single_digit_hour_then_parse_date_part() {
			assertEquals(Optional.of(LocalDate.of(2024, 5, 19)), this.dateExtractor.extract("2024-05-19 7:03:45"));
		}

		@Test
		void given_american_only_date_then_return_empty() {
			assertEquals(Optional.empty(), this.dateExtractor.extract("3/25/2024"));
		}

		@Test
		void given_american_short_year_only_date_then_return_empty() {
			assertEquals(Optional.empty(), this.dateExtractor.extract("6/30/22"));
		}

		@Test
		void given_named_month_english_format_date_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2023, 11, 9)), this.dateExtractor.extract("9 Nov 2023"));
		}

		@Test
		void given_named_month_spanish_format_date_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2025, 1, 17)), this.dateExtractor.extract("17 ene 2025"));
		}

		@Test
		void given_unparseable_value_then_return_empty() {
			assertEquals(Optional.empty(), this.dateExtractor.extract("::invalid-date::"));
		}

	}

	@Nested
	class American {

		private DateExtractor dateExtractor;

		@BeforeEach
		void setUp() {
			this.dateExtractor = DateExtractor.american();
		}

		@Test
		void given_iso_format_date_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2025, 11, 18)), this.dateExtractor.extract("2025-11-18"));
		}

		@Test
		void given_american_format_date_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2021, 11, 30)), this.dateExtractor.extract("11/30/2021"));
		}

		@Test
		void given_american_short_year_format_date_then_parse_value() {
			assertEquals(Optional.of(LocalDate.of(2023, 4, 28)), this.dateExtractor.extract("4/28/23"));
		}

		@Test
		void given_iso_format_datetime_then_parse_date_part() {
			assertEquals(Optional.of(LocalDate.of(2024, 12, 1)), this.dateExtractor.extract("2024-12-01 23:59:00"));
		}

		@Test
		void given_iso_format_datetime_with_single_digit_hour_then_parse_date_part() {
			assertEquals(Optional.of(LocalDate.of(2025, 9, 22)), this.dateExtractor.extract("2025-09-22 5:11:30"));
		}

		@Test
		void given_ambiguous_date_then_prefer_american_format() {
			assertEquals(Optional.of(LocalDate.of(2024, 3, 4)), this.dateExtractor.extract("3/4/2024"));
		}

		@Test
		void given_european_only_date_then_return_empty() {
			assertEquals(Optional.empty(), this.dateExtractor.extract("25/3/2024"));
		}

		@Test
		void given_european_short_year_only_date_then_return_empty() {
			assertEquals(Optional.empty(), this.dateExtractor.extract("28/4/25"));
		}

		@Test
		void given_named_month_format_date_then_return_empty() {
			assertEquals(Optional.empty(), this.dateExtractor.extract("23 feb 2026"));
		}

		@Test
		void given_unparseable_value_then_return_empty() {
			assertEquals(Optional.empty(), this.dateExtractor.extract("::invalid-date::"));
		}

	}

}
