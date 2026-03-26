package es.tatai.obolus.back.domain.service.transaction_extractor;

import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;
import es.tatai.obolus.back.domain.model.TabularData;
import es.tatai.obolus.back.domain.model.TabularRow;
import es.tatai.obolus.back.domain.model.TransactionDraft;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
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
			.map((TabularRow row) -> new TransactionDraft(
				this.textExtractor.extract(row, this.fileConfiguration.dateColumn()).flatMap(dateExtractor::extract),
				this.textExtractor.extract(row, this.fileConfiguration.textColumn()),
				this.textExtractor.extract(row, this.fileConfiguration.amountColumn())
					.flatMap(this.amountExtractor::extract)
			))
			.toList();
	}

}
