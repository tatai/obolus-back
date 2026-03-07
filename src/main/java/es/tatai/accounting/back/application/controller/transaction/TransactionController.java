package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.domain.exception.Base64EncodingException;
import es.tatai.accounting.back.domain.exception.InvalidTabularDataException;
import es.tatai.accounting.back.domain.exception.ProjectConfigurationException;
import es.tatai.accounting.back.domain.use_case.transaction.ProcessTransactionsFileUseCase;
import es.tatai.accounting.back.domain.util.Base64Encoder;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RequiredArgsConstructor
@RestController
public class TransactionController {

	private final ProcessTransactionsFileUseCase processTransactionsFileUseCase;
	private final TransactionResponseMapper transactionResponseMapper;
	private final Base64Encoder base64Encoder;

	@PostMapping("/transactions/import")
	public ResponseEntity<TransactionImportResponse> importTransactions(
		@RequestBody @Valid TransactionImportRequest request
	) throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException, IOException {
		return ResponseEntity.ok(
			new TransactionImportResponse(
				this.processTransactionsFileUseCase.execute(
						request.getProductId(),
						this.base64Encoder.decode(request.getFile())
					)
					.stream()
					.map(this.transactionResponseMapper::map)
					.toList()
			)
		);
	}

}
