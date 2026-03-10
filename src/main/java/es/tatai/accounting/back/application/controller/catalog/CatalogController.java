package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.domain.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class CatalogController {

	private final AccountRepository accountRepository;
	private final CatalogAccountResponseMapper catalogAccountResponseMapper;

	@GetMapping("/catalog/accounts")
	public ResponseEntity<CatalogAccountsResponse> accounts() {
		return ResponseEntity.ok(new CatalogAccountsResponse(
			this.accountRepository.findAll().stream()
				.map(this.catalogAccountResponseMapper::map)
				.toList()
		));
	}

}
