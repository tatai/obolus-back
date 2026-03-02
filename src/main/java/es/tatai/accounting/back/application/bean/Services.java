package es.tatai.accounting.back.application.bean;

import es.tatai.accounting.back.domain.service.TabularDataParser;
import es.tatai.accounting.back.domain.service.TransactionExtractor;
import es.tatai.accounting.back.infrastructure.service.CsvTabularDataParser;
import es.tatai.accounting.back.infrastructure.service.LocalTransactionExtractor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Services {

	@Bean
	public TabularDataParser tabularDataParser() {
		return new CsvTabularDataParser();
	}

	@Bean
	public TransactionExtractor transactionExtractor() {
		return new LocalTransactionExtractor();
	}

}
