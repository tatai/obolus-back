package es.tatai.accounting.back.domain.service.transaction_extractor;

import es.tatai.accounting.back.domain.model.ProjectFileConfiguration;
import es.tatai.accounting.back.domain.model.TabularData;
import es.tatai.accounting.back.domain.model.TabularRow;
import es.tatai.accounting.back.domain.model.TransactionDraft;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.StreamSupport;

@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
public class TransactionExtractor {

	private final TextExtractor textExtractor;
	private final DateExtractor dateExtractor;
	private final AmountExtractor amountExtractor;

	public List<TransactionDraft> extract(
		TabularData data,
		ProjectFileConfiguration configuration
	) {
		return StreamSupport.stream(data.rows(configuration.startRow()).spliterator(), false)
			.map((TabularRow row) -> new TransactionDraft(
				this.textExtractor.extract(row, configuration.dateColumn()).flatMap(this.dateExtractor::extract),
				this.textExtractor.extract(row, configuration.textColumn()),
				this.textExtractor.extract(row, configuration.amountColumn()).flatMap(this.amountExtractor::extract)
			))
			.toList();
	}

}
