package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.application.configuration.properties.AppProperties;
import es.tatai.obolus.back.domain.exception.Base64EncodingException;
import es.tatai.obolus.back.domain.exception.InvalidTabularDataException;
import es.tatai.obolus.back.domain.exception.ProjectConfigurationException;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.model.TransactionCreateInput;
import es.tatai.obolus.back.domain.model.TransactionDateFilter;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
import es.tatai.obolus.back.domain.use_case.transaction.ListTransactionsUseCase;
import es.tatai.obolus.back.domain.use_case.transaction.ProcessTransactionsFileUseCase;
import es.tatai.obolus.back.domain.util.Base64Encoder;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
public class TransactionController {

	private final ListTransactionsUseCase listTransactionsUseCase;
	private final ProcessTransactionsFileUseCase processTransactionsFileUseCase;
	private final TransactionRepository transactionRepository;
	private final TransactionDraftResponseMapper transactionDraftResponseMapper;
	private final TransactionResponseMapper transactionResponseMapper;
	private final TransactionListResponseMapper transactionListResponseMapper;
	private final Base64Encoder base64Encoder;
	private final AppProperties appProperties;

	@GetMapping("/transactions")
	public ResponseEntity<TransactionListResponse> list(
		@RequestParam(name = "page", defaultValue = "0") int page,
		@RequestParam(name = "fromDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
		@RequestParam(name = "toDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate
	) {
		return ResponseEntity.ok(
			this.transactionListResponseMapper.map(
				this.listTransactionsUseCase.execute(
					page,
					this.appProperties.getTransactions().getPageSize(),
					new TransactionDateFilter(Optional.ofNullable(fromDate), Optional.ofNullable(toDate))
				)
			)
		);
	}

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
