package es.tatai.obolus.back.domain.service.transaction_extractor;

import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;
import es.tatai.obolus.back.domain.model.TabularData;
import es.tatai.obolus.back.domain.model.TabularRow;
import es.tatai.obolus.back.domain.model.TransactionDraft;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.StreamSupport;

@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
public class TransactionExtractor {

	private final ProjectFileConfiguration fileConfiguration;
	private final TextExtractor textExtractor;
	private final DateExtractor dateExtractor;
	private final AmountExtractor amountExtractor;

	public List<TransactionDraft> extract(TabularData data) {
		return StreamSupport.stream(data.rows(fileConfiguration.startRow()).spliterator(), false)
			.map((TabularRow row) -> new TransactionDraft(
				this.textExtractor.extract(row, fileConfiguration.dateColumn()).flatMap(this.dateExtractor::extract),
				this.textExtractor.extract(row, fileConfiguration.textColumn()),
				this.textExtractor.extract(row, fileConfiguration.amountColumn()).flatMap(this.amountExtractor::extract)
			))
			.toList();
	}

}
