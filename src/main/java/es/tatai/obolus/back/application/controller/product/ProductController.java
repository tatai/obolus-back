package es.tatai.obolus.back.application.controller.product;

import es.tatai.obolus.back.application.validation.ProductIdIsAvailable;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Product;
import es.tatai.obolus.back.domain.model.UpdateProductFileConfigurationInput;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import es.tatai.obolus.back.domain.use_case.product.UpdateProductFileConfigurationUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
public class ProductController {

	private final ProductRepository productRepository;
	private final ProductResponseMapper productResponseMapper;
	private final ProductFileConfigurationResponseMapper productFileConfigurationResponseMapper;
	private final UpdateProductFileConfigurationUseCase updateProductFileConfigurationUseCase;

	@GetMapping("/products")
	public ResponseEntity<ProductListResponse> list() {
		return ResponseEntity.ok(
			new ProductListResponse(
				this.productRepository.findAll()
					.stream()
					.map(this.productResponseMapper::map)
					.toList()
			)
		);
	}

	@GetMapping("/products/{id}")
	public ResponseEntity<ProductResponse> detail(@PathVariable("id") Product product) {
		return ResponseEntity.ok(this.productResponseMapper.map(product));
	}

	@PostMapping("/products")
	public ResponseEntity<ProductResponse> create(@RequestBody @Valid ProductCreateRequest request) throws ResourceCreateException {
		return ResponseEntity.ok(this.productResponseMapper.map(this.productRepository.create(
			request.getName(),
			request.getAccountId()
		)));
	}

	@PutMapping("/products/{id}")
	public ResponseEntity<ProductResponse> update(
		@PathVariable("id") @ProductIdIsAvailable UUID id,
		@RequestBody @Valid ProductUpdateRequest request
	) throws ResourceUpdateException, ResourceNotAvailableException {
		return ResponseEntity.ok(this.productResponseMapper.map(this.productRepository.update(
			id,
			request.getName(),
			request.getAccountId()
		)));
	}

	@GetMapping("/products/{id}/file-configuration")
	public ResponseEntity<ProductFileConfigurationResponse> getFileConfiguration(
		@PathVariable("id") @ProductIdIsAvailable UUID id
	) throws ResourceNotAvailableException {
		return this.productRepository.configuration(id)
			.map(this.productFileConfigurationResponseMapper::map)
			.map(ResponseEntity::ok)
			.orElseThrow(() -> new ResourceNotAvailableException("No file configuration found for product with id "
				+ id));
	}

	@PostMapping("/products/{id}/file-configuration")
	public ResponseEntity<ProductFileConfigurationResponse> updateFileConfiguration(
		@PathVariable("id") @ProductIdIsAvailable UUID id,
		@RequestBody @Valid ProductFileConfigurationRequest request
	) throws ResourceUpdateException, ResourceNotAvailableException {
		return ResponseEntity.ok(this.productFileConfigurationResponseMapper.map(
			this.updateProductFileConfigurationUseCase.execute(
				id,
				request.getFileType(),
				new UpdateProductFileConfigurationInput(
					request.getStartRow(),
					request.getDateColumn(),
					request.getTextColumn(),
					request.getAmountColumn(),
					request.getSeparator(),
					Optional.ofNullable(request.getFeeColumn())
				)
			)
		));
	}

}


