package es.tatai.accounting.back.application.bean;

import es.tatai.accounting.back.domain.service.TabularDataParser;
import es.tatai.accounting.back.domain.service.transaction_extractor.AmountExtractor;
import es.tatai.accounting.back.domain.service.transaction_extractor.TextExtractor;
import es.tatai.accounting.back.domain.service.transaction_extractor.TransactionExtractorFactory;
import es.tatai.accounting.back.infrastructure.service.CsvTabularDataParser;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Services {

	@Bean
	public TabularDataParser tabularDataParser() {
		return new CsvTabularDataParser();
	}

	@Bean
	public TransactionExtractorFactory transactionExtractorFactory(
		TextExtractor textExtractor,
		AmountExtractor amountExtractor
	) {
		return new TransactionExtractorFactory(textExtractor, amountExtractor);
	}

	@Bean
	public TextExtractor textExtractor() {
		return new TextExtractor();
	}

	@Bean
	public AmountExtractor amountExtractor() {
		return new AmountExtractor();
	}

}
