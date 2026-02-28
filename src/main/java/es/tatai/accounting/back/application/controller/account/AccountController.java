package es.tatai.accounting.back.application.controller.account;

import es.tatai.accounting.back.application.validation.AccountIsAvailable;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.Account;
import es.tatai.accounting.back.domain.repository.AccountRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RequiredArgsConstructor
@RestController
public class AccountController {

	private final AccountRepository accountRepository;
	private final AccountResponseMapper accountResponseMapper;

	@GetMapping("/accounts")
	public ResponseEntity<AccountListResponse> list() {
		return ResponseEntity.ok(
			new AccountListResponse(
				this.accountRepository.findAll()
					.stream()
					.map(this.accountResponseMapper::map)
					.toList()
			)
		);
	}

	@GetMapping("/accounts/{id}")
	public ResponseEntity<AccountResponse> detail(@PathVariable("id") Account account) {
		return ResponseEntity.ok(this.accountResponseMapper.map(account));
	}

	@PostMapping("/accounts")
	public ResponseEntity<AccountResponse> create(@RequestBody @Valid AccountCreateRequest request) throws ResourceCreateException {
		return ResponseEntity.ok(this.accountResponseMapper.map(this.accountRepository.create(request.getName())));
	}

	@PutMapping("/accounts/{id}")
	public ResponseEntity<AccountResponse> update(
		@PathVariable("id") @AccountIsAvailable UUID id,
		@RequestBody @Valid AccountUpdateRequest request
	) throws ResourceUpdateException, ResourceNotAvailableException {
		return ResponseEntity.ok(this.accountResponseMapper.map(this.accountRepository.update(id, request.getName())));
	}

}
