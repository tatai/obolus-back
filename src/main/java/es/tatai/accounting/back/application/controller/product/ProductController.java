package es.tatai.accounting.back.application.controller.product;

import es.tatai.accounting.back.application.controller.account.AccountResponseMapper;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.model.Product;
import es.tatai.accounting.back.domain.repository.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class ProductController {

	private final ProductRepository productRepository;
	private final AccountResponseMapper accountResponseMapper;

	@GetMapping("/products")
	public ResponseEntity<ProductListResponse> list() {
		return ResponseEntity.ok(
			new ProductListResponse(
				this.productRepository.findAll()
					.stream()
					.map(this::map)
					.toList()
			)
		);
	}

	@PostMapping("/products")
	public ResponseEntity<ProductResponse> create(@RequestBody @Valid ProductCreateRequest request) throws ResourceCreateException {
		return ResponseEntity.ok(this.map(this.productRepository.create(request.getName(), request.getAccountId())));
	}

	private ProductResponse map(Product product) {
		return new ProductResponse(
			product.id(),
			product.name(),
			this.accountResponseMapper.map(product.account())
		);
	}

}


