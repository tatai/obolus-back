package es.tatai.obolus.back.domain.service.transaction_extractor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class DateFormatDetectorTest {

	@InjectMocks
	private DateFormatDetector detector;

	@Test
	void given_date_with_first_segment_above_twelve_then_detect_european_format() {
		DateExtractor extractor = this.detector.detect(List.of("15/3/2024", "5/7/2023", "20/1/2022"));

		assertEquals(Optional.of(LocalDate.of(2024, 3, 15)), extractor.extract("15/3/2024"));
		assertEquals(Optional.empty(), extractor.extract("3/25/2024"));
	}

	@Test
	void given_date_with_second_segment_above_twelve_then_detect_american_format() {
		DateExtractor extractor = this.detector.detect(List.of("3/25/2024", "1/18/2023", "6/30/2022"));

		assertEquals(Optional.of(LocalDate.of(2024, 3, 25)), extractor.extract("3/25/2024"));
		assertEquals(Optional.empty(), extractor.extract("25/3/2024"));
	}

	@Test
	void given_only_ambiguous_dates_then_use_default_format_order() {
		DateExtractor extractor = this.detector.detect(List.of("3/4/2024", "5/6/2023", "1/2/2022"));

		assertEquals(Optional.of(LocalDate.of(2024, 4, 3)), extractor.extract("3/4/2024"));
	}

	@Test
	void given_empty_list_then_use_default_format_order() {
		DateExtractor extractor = this.detector.detect(List.of());

		assertEquals(Optional.of(LocalDate.of(2024, 4, 3)), extractor.extract("3/4/2024"));
	}

	@Test
	void given_iso_format_dates_only_then_use_default_format_order() {
		DateExtractor extractor = this.detector.detect(List.of("2024-03-15", "2023-11-07"));

		assertEquals(Optional.of(LocalDate.of(2024, 3, 15)), extractor.extract("2024-03-15"));
		assertEquals(Optional.of(LocalDate.of(2024, 4, 3)), extractor.extract("3/4/2024"));
	}

	@Test
	void given_mixed_ambiguous_and_unambiguous_european_dates_then_detect_european_format() {
		DateExtractor extractor = this.detector.detect(List.of("3/4/2024", "28/11/2024", "7/2/2024"));

		assertEquals(Optional.of(LocalDate.of(2024, 11, 28)), extractor.extract("28/11/2024"));
		assertEquals(Optional.empty(), extractor.extract("3/25/2024"));
	}

}
