package es.tatai.accounting.back.domain.use_case.transaction;

import es.tatai.accounting.back.domain.exception.InvalidTabularDataException;
import es.tatai.accounting.back.domain.exception.ProjectConfigurationException;
import es.tatai.accounting.back.domain.model.ProductConfiguration;
import es.tatai.accounting.back.domain.model.ProjectFileConfiguration;
import es.tatai.accounting.back.domain.model.TransactionDraft;
import es.tatai.accounting.back.domain.repository.ProductRepository;
import es.tatai.accounting.back.domain.service.TabularDataParser;
import es.tatai.accounting.back.domain.service.transaction_extractor.TransactionExtractorFactory;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public class ProcessTransactionsFileUseCase {

	private final ProductRepository productRepository;
	private final TabularDataParser tabularDataParser;
	private final TransactionExtractorFactory transactionExtractorFactory;

	public List<TransactionDraft> execute(
		UUID productId,
		byte[] transactionsFileContent
	) throws ProjectConfigurationException, InvalidTabularDataException {
		ProductConfiguration configuration = this.productRepository.configuration(productId)
			.orElseThrow(() -> new ProjectConfigurationException("No configuration found for product " + productId));

		ProjectFileConfiguration fileConfiguration = configuration.fileConfiguration();

		return this.transactionExtractorFactory.create(fileConfiguration)
			.extract(
				this.tabularDataParser.parse(transactionsFileContent, fileConfiguration.separator()),
				fileConfiguration
			);
	}

}
