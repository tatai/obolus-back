package es.tatai.obolus.back.application.controller.merchant;

import es.tatai.obolus.back.application.configuration.properties.AppProperties;
import es.tatai.obolus.back.application.validation.MerchantIdIsAvailable;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Merchant;
import es.tatai.obolus.back.domain.model.MerchantFilter;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import es.tatai.obolus.back.domain.use_case.merchant.ListMerchantsUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class MerchantController {

	private final ListMerchantsUseCase listMerchantsUseCase;
	private final MerchantRepository merchantRepository;
	private final MerchantResponseMapper merchantResponseMapper;
	private final MerchantListResponseMapper merchantListResponseMapper;
	private final AppProperties appProperties;

	@GetMapping("/merchants")
	public ResponseEntity<MerchantListResponse> list(
		@RequestParam(name = "page", defaultValue = "0") int page,
		@RequestParam(name = "name", required = false) String name
	) {
		return ResponseEntity.ok(
			this.merchantListResponseMapper.map(
				this.listMerchantsUseCase.execute(
					page,
					this.appProperties.getMerchants().getPageSize(),
					new MerchantFilter(Optional.ofNullable(name))
				)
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
			request.getName()
		)));
	}

	@PutMapping("/merchants/{id}")
	public ResponseEntity<MerchantResponse> update(
		@PathVariable("id") @MerchantIdIsAvailable UUID id,
		@RequestBody @Valid MerchantUpdateRequest request
	) throws ResourceUpdateException, ResourceNotAvailableException {
		return ResponseEntity.ok(this.merchantResponseMapper.map(this.merchantRepository.update(
			id,
			request.getName()
		)));
	}

}
