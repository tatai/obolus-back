package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.domain.exception.Base64EncodingException;
import es.tatai.accounting.back.domain.exception.InvalidTabularDataException;
import es.tatai.accounting.back.domain.exception.ProjectConfigurationException;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.model.TransactionCreateInput;
import es.tatai.accounting.back.domain.repository.TransactionRepository;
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
	private final TransactionRepository transactionRepository;
	private final TransactionDraftResponseMapper transactionDraftResponseMapper;
	private final TransactionResponseMapper transactionResponseMapper;
	private final Base64Encoder base64Encoder;

	@PostMapping("/transactions")
	public ResponseEntity<TransactionResponse> create(@RequestBody @Valid TransactionCreateRequest request)
		throws ResourceCreateException {
		return ResponseEntity.ok(
			this.transactionResponseMapper.map(
				this.transactionRepository.create(
					new TransactionCreateInput(
						request.getDate(),
						request.getText(),
						request.getAmount(),
						request.getMerchantId(),
						request.getPlaceId(),
						request.getProductId(),
						request.getCategoryId()
					)
				)
			)
		);
	}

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
					.map(this.transactionDraftResponseMapper::map)
					.toList()
			)
		);
	}

}
