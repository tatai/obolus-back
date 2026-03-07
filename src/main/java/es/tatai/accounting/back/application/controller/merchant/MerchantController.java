package es.tatai.accounting.back.application.controller.merchant;

import es.tatai.accounting.back.application.validation.MerchantIdIsAvailable;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.Merchant;
import es.tatai.accounting.back.domain.repository.MerchantRepository;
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

@RestController
@RequiredArgsConstructor
public class MerchantController {

	private final MerchantRepository merchantRepository;
	private final MerchantResponseMapper merchantResponseMapper;

	@GetMapping("/merchants")
	public ResponseEntity<MerchantListResponse> list() {
		return ResponseEntity.ok(
			new MerchantListResponse(
				this.merchantRepository.findAll()
					.stream()
					.map(this.merchantResponseMapper::map)
					.toList()
			)
		);
	}

	@GetMapping("/merchants/{id}")
	public ResponseEntity<MerchantResponse> detail(@PathVariable("id") Merchant merchant) {
		return ResponseEntity.ok(this.merchantResponseMapper.map(merchant));
	}

	@PostMapping("/merchants")
	public ResponseEntity<MerchantResponse> create(@RequestBody @Valid MerchantCreateRequest request) throws ResourceCreateException {
		return ResponseEntity.ok(this.merchantResponseMapper.map(this.merchantRepository.create(
			request.getName(),
			request.getLabel()
		)));
	}

	@PutMapping("/merchants/{id}")
	public ResponseEntity<MerchantResponse> update(
		@PathVariable("id") @MerchantIdIsAvailable UUID id,
		@RequestBody @Valid MerchantUpdateRequest request
	) throws ResourceUpdateException, ResourceNotAvailableException {
		return ResponseEntity.ok(this.merchantResponseMapper.map(this.merchantRepository.update(
			id,
			request.getName(),
			request.getLabel()
		)));
	}

}
