package es.tatai.obolus.back.domain.service.transaction_extractor;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class DateExtractor {

	private static final DateTimeFormatter NAMED_MONTH_EN = new DateTimeFormatterBuilder()
		.parseCaseInsensitive()
		.appendPattern("d MMM yyyy")
		.toFormatter(Locale.ENGLISH);

	private static final DateTimeFormatter NAMED_MONTH_ES = new DateTimeFormatterBuilder()
		.parseCaseInsensitive()
		.appendPattern("d MMM yyyy")
		.toFormatter(Locale.forLanguageTag("es"));

	private static final List<DateTimeFormatter> EUROPEAN_FORMATTERS = List.of(
		DateTimeFormatter.ofPattern("yyyy-MM-dd[ HH:mm:ss]"),
		DateTimeFormatter.ofPattern("d/M/yyyy"),
		DateTimeFormatter.ofPattern("d/M/yy"),
		NAMED_MONTH_EN,
		NAMED_MONTH_ES
	);

	private static final List<DateTimeFormatter> AMERICAN_FORMATTERS = List.of(
		DateTimeFormatter.ofPattern("yyyy-MM-dd[ HH:mm:ss]"),
		DateTimeFormatter.ofPattern("M/d/yyyy"),
		DateTimeFormatter.ofPattern("M/d/yy")
	);

	private static final List<DateTimeFormatter> AUTO_DETECT_FORMATTERS = List.of(
		DateTimeFormatter.ofPattern("yyyy-MM-dd[ HH:mm:ss]"),
		DateTimeFormatter.ofPattern("d/M/yyyy"),
		DateTimeFormatter.ofPattern("M/d/yyyy"),
		DateTimeFormatter.ofPattern("d/M/yy"),
		DateTimeFormatter.ofPattern("M/d/yy"),
		NAMED_MONTH_EN,
		NAMED_MONTH_ES
	);

	public static DateExtractor european() {
		return new DateExtractor(EUROPEAN_FORMATTERS);
	}

	public static DateExtractor american() {
		return new DateExtractor(AMERICAN_FORMATTERS);
	}

	public static DateExtractor autoDetect() {
		return new DateExtractor(AUTO_DETECT_FORMATTERS);
	}

	private final List<DateTimeFormatter> formatters;

	public Optional<LocalDate> extract(String value) {
		for(DateTimeFormatter formatter : this.formatters) {
			try {
				return Optional.of(LocalDate.parse(value, formatter));
			} catch(DateTimeParseException ignored) {
			}
		}
		return Optional.empty();
	}

}
