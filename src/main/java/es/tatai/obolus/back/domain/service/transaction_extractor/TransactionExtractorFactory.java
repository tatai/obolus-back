package es.tatai.obolus.back.domain.service.transaction_extractor;

import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class TransactionExtractorFactory {

	private final TextExtractor textExtractor;
	private final DateFormatDetector dateFormatDetector;
	private final AmountExtractor amountExtractor;

	public TransactionExtractor create(ProjectFileConfiguration configuration) {
		return new TransactionExtractor(
			configuration,
			this.textExtractor,
			this.dateFormatDetector,
			this.amountExtractor
		);
	}

}
