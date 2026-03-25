package es.tatai.obolus.back.application.bean;

import es.tatai.obolus.back.domain.service.PredictionService;
import es.tatai.obolus.back.domain.service.TabularDataParserFactory;
import es.tatai.obolus.back.domain.service.transaction_extractor.AmountExtractor;
import es.tatai.obolus.back.domain.service.transaction_extractor.DateFormatDetector;
import es.tatai.obolus.back.domain.service.transaction_extractor.TextExtractor;
import es.tatai.obolus.back.domain.service.transaction_extractor.TransactionExtractorFactory;
import es.tatai.obolus.back.infrastructure.api.PredictionApi;
import es.tatai.obolus.back.infrastructure.service.CsvTabularDataParser;
import es.tatai.obolus.back.infrastructure.service.ExcelTabularDataParser;
import es.tatai.obolus.back.infrastructure.service.LocalPredictionService;
import es.tatai.obolus.back.infrastructure.service.LocalTabularDataParserFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Services {

	@Bean
	public TabularDataParserFactory tabularDataParserFactory() {
		return new LocalTabularDataParserFactory(
			new CsvTabularDataParser(),
			new ExcelTabularDataParser()
		);
	}

	@Bean
	public TransactionExtractorFactory transactionExtractorFactory(
		TextExtractor textExtractor,
		DateFormatDetector dateFormatDetector,
		AmountExtractor amountExtractor
	) {
		return new TransactionExtractorFactory(textExtractor, dateFormatDetector, amountExtractor);
	}

	@Bean
	public TextExtractor textExtractor() {
		return new TextExtractor();
	}

	@Bean
	public AmountExtractor amountExtractor() {
		return new AmountExtractor();
	}

	@Bean
	public DateFormatDetector dateFormatDetector() {
		return new DateFormatDetector();
	}

	@Bean
	public PredictionService predictionService(PredictionApi predictionApi) {
		return new LocalPredictionService(predictionApi);
	}

}
