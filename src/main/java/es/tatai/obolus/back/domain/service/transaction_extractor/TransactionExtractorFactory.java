package es.tatai.obolus.back.domain.service.transaction_extractor;

import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;
import lombok.RequiredArgsConstructor;

import java.time.format.DateTimeFormatter;

@RequiredArgsConstructor
public class TransactionExtractorFactory {

	private final TextExtractor textExtractor;
	private final AmountExtractor amountExtractor;

	public TransactionExtractor create(ProjectFileConfiguration configuration) {
		return new TransactionExtractor(
			configuration,
			this.textExtractor,
			new DateExtractor(DateTimeFormatter.ofPattern(configuration.dateFormat())),
			this.amountExtractor
		);
	}

}
