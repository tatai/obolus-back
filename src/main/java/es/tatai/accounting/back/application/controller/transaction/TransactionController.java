package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.domain.exception.InvalidCsvException;
import es.tatai.accounting.back.domain.model.CsvMappingConfiguration;
import es.tatai.accounting.back.domain.model.Transaction;
import es.tatai.accounting.back.domain.service.TabularDataParser;
import es.tatai.accounting.back.domain.service.TransactionExtractor;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Base64;
import java.util.List;

@RequiredArgsConstructor
@RestController
public class TransactionController {

	private final TabularDataParser tabularDataParser;
	private final TransactionExtractor transactionExtractor;
	private final TransactionResponseMapper transactionResponseMapper;

	@PostMapping("/transactions/import")
	public ResponseEntity<TransactionImportResponse> importTransactions(
		@RequestBody @Valid TransactionImportRequest request
	) throws InvalidCsvException {
		CsvMappingConfiguration configuration = CsvMappingConfiguration.defaultConfiguration();

		byte[] fileContent = decodeBase64(request.getFile());
		List<String[]> tabularData = this.tabularDataParser.parse(fileContent, configuration.separator());
		List<Transaction> transactions = this.transactionExtractor.extract(tabularData, configuration);

		return ResponseEntity.ok(new TransactionImportResponse(
			transactions.stream()
				.map(this.transactionResponseMapper::map)
				.toList()
		));
	}

	private byte[] decodeBase64(String base64) throws InvalidCsvException {
		try {
			return Base64.getDecoder().decode(base64);
		} catch (IllegalArgumentException e) {
			throw new InvalidCsvException("Invalid base64 content", e);
		}
	}

}
