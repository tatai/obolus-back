package es.tatai.accounting.back.application.controller.product;

import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.model.Product;
import es.tatai.accounting.back.domain.repository.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
public class ProductController {

	private final ProductRepository productRepository;
	private final ProductResponseMapper productResponseMapper;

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
		return ResponseEntity.ok(this.productResponseMapper.map(this.productRepository.create(request.getName(), request.getAccountId())));
	}

}


