package es.tatai.accounting.back.application.controller.product;

import es.tatai.accounting.back.application.controller.account.AccountResponseMapper;
import es.tatai.accounting.back.domain.model.Product;
import es.tatai.accounting.back.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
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

	private ProductResponse map(Product product) {
		return new ProductResponse(
			product.id(),
			product.name(),
			this.accountResponseMapper.map(product.account())
		);
	}

}


