package es.tatai.obolus.back.domain.service.transaction_extractor;

import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;
import es.tatai.obolus.back.domain.model.TabularData;
import es.tatai.obolus.back.domain.model.TabularRow;
import es.tatai.obolus.back.domain.model.TransactionDraft;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
public class TransactionExtractor {

	private final ProjectFileConfiguration fileConfiguration;
	private final TextExtractor textExtractor;
	private final DateFormatDetector dateFormatDetector;
	private final AmountExtractor amountExtractor;

	public List<TransactionDraft> extract(TabularData data) {
		Iterable<TabularRow> rows = data.rows(this.fileConfiguration.startRow());

		List<String> dateStrings = StreamSupport.stream(rows.spliterator(), false)
			.map((TabularRow row) -> this.textExtractor.extract(row, this.fileConfiguration.dateColumn()))
			.flatMap(Optional::stream)
			.toList();

		DateExtractor dateExtractor = this.dateFormatDetector.detect(dateStrings);

		return StreamSupport.stream(rows.spliterator(), false)
			.flatMap((TabularRow row) -> this.draftsForRow(row, dateExtractor))
			.toList();
	}

	private Stream<TransactionDraft> draftsForRow(TabularRow row, DateExtractor dateExtractor) {
		Optional<LocalDate> date = this.textExtractor.extract(row, this.fileConfiguration.dateColumn())
			.flatMap(dateExtractor::extract);
		Optional<String> text = this.textExtractor.extract(row, this.fileConfiguration.textColumn());

		if (this.fileConfiguration.feeColumn().isEmpty()) {
			return Stream.of(new TransactionDraft(
				date,
				text,
				this.textExtractor.extract(row, this.fileConfiguration.amountColumn())
					.flatMap(this.amountExtractor::extract)
			));
		}

		Optional<BigDecimal> mainAmount = this.textExtractor.extract(row, this.fileConfiguration.amountColumn())
			.flatMap(this.amountExtractor::extract);
		Optional<BigDecimal> feeAmount = this.textExtractor.extract(row, this.fileConfiguration.feeColumn().get())
			.flatMap(this.amountExtractor::extract);

		Stream.Builder<TransactionDraft> builder = Stream.builder();
		mainAmount.filter((BigDecimal amount) -> amount.compareTo(BigDecimal.ZERO) != 0)
			.ifPresent((BigDecimal amount) -> builder.accept(new TransactionDraft(date, text, Optional.of(amount))));
		feeAmount.filter((BigDecimal fee) -> fee.compareTo(BigDecimal.ZERO) != 0)
			.ifPresent((BigDecimal fee) -> builder.accept(new TransactionDraft(date, text, Optional.of(fee.negate()))));
		return builder.build();
	}

}
