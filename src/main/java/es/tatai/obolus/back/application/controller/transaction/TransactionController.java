package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.application.configuration.properties.AppProperties;
import es.tatai.obolus.back.application.validation.TransactionIsAvailable;
import es.tatai.obolus.back.domain.exception.Base64EncodingException;
import es.tatai.obolus.back.domain.exception.InvalidTabularDataException;
import es.tatai.obolus.back.domain.exception.ProjectConfigurationException;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceDeleteException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.model.TransactionCreateInput;
import es.tatai.obolus.back.domain.model.TransactionFilter;
import es.tatai.obolus.back.domain.model.TransactionUpdateInput;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
import es.tatai.obolus.back.domain.use_case.transaction.ListTransactionsUseCase;
import es.tatai.obolus.back.domain.use_case.transaction.ProcessTransactionsFileUseCase;
import es.tatai.obolus.back.domain.util.Base64Encoder;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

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
		@RequestParam(
			name = "fromDate",
			required = false
		) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
		@RequestParam(
			name = "toDate",
			required = false
		) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
		@RequestParam(name = "description", required = false) String description,
		@RequestParam(name = "minAmount", required = false) BigDecimal minAmount,
		@RequestParam(name = "maxAmount", required = false) BigDecimal maxAmount,
		@RequestParam(name = "merchantId", required = false) List<UUID> merchantIds,
		@RequestParam(name = "placeId", required = false) List<UUID> placeIds,
		@RequestParam(name = "categoryId", required = false) List<UUID> categoryIds,
		@RequestParam(name = "productId", required = false) List<UUID> productIds,
		@RequestParam(name = "comment", required = false) String comment
	) {
		return ResponseEntity.ok(
			this.transactionListResponseMapper.map(
				this.listTransactionsUseCase.execute(
					page,
					this.appProperties.getTransactions().getPageSize(),
					new TransactionFilter(
						Optional.ofNullable(fromDate),
						Optional.ofNullable(toDate),
						Optional.ofNullable(description),
						Optional.ofNullable(minAmount),
						Optional.ofNullable(maxAmount),
						Optional.ofNullable(merchantIds),
						Optional.ofNullable(placeIds),
						Optional.ofNullable(categoryIds),
						Optional.ofNullable(productIds),
						Optional.ofNullable(comment)
					)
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
						request.getCategoryId(),
						request.getComment()
					)
				)
			)
		);
	}

	@GetMapping("/transactions/{id}")
	public ResponseEntity<TransactionResponse> detail(@PathVariable("id") Transaction transaction) {
		return ResponseEntity.ok(this.transactionResponseMapper.map(transaction));
	}

	@PutMapping("/transactions/{id}")
	public ResponseEntity<TransactionResponse> update(
		@PathVariable("id") @TransactionIsAvailable UUID id,
		@RequestBody @Valid TransactionUpdateRequest request
	) throws ResourceUpdateException, ResourceNotAvailableException {
		return ResponseEntity.ok(
			this.transactionResponseMapper.map(
				this.transactionRepository.update(
					id,
					new TransactionUpdateInput(
						request.getDate(),
						request.getText(),
						request.getAmount(),
						request.getMerchantId(),
						request.getPlaceId(),
						request.getProductId(),
						request.getCategoryId(),
						request.getComment()
					)
				)
			)
		);
	}

	@DeleteMapping("/transactions/{id}")
	public ResponseEntity<Void> delete(
		@PathVariable("id") @TransactionIsAvailable UUID id
	) throws ResourceDeleteException, ResourceNotAvailableException {
		this.transactionRepository.delete(id);
		return ResponseEntity.noContent().build();
	}

	@PostMapping("/transactions/import")
	public ResponseEntity<TransactionImportResponse> importTransactions(
		@RequestBody @Valid TransactionImportRequest request
	) throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException {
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
