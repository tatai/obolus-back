package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.domain.repository.AccountRepository;
import es.tatai.accounting.back.domain.repository.CategoryGroupRepository;
import es.tatai.accounting.back.domain.repository.CategoryRepository;
import es.tatai.accounting.back.domain.repository.MerchantRepository;
import es.tatai.accounting.back.domain.repository.PlaceRepository;
import es.tatai.accounting.back.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class CatalogController {

	private final AccountRepository accountRepository;
	private final CatalogAccountResponseMapper catalogAccountResponseMapper;
	private final ProductRepository productRepository;
	private final CatalogProductResponseMapper catalogProductResponseMapper;
	private final CategoryGroupRepository categoryGroupRepository;
	private final CatalogCategoryGroupResponseMapper catalogCategoryGroupResponseMapper;
	private final CategoryRepository categoryRepository;
	private final CatalogCategoryResponseMapper catalogCategoryResponseMapper;
	private final MerchantRepository merchantRepository;
	private final CatalogMerchantResponseMapper catalogMerchantResponseMapper;
	private final PlaceRepository placeRepository;
	private final CatalogPlaceResponseMapper catalogPlaceResponseMapper;

	@GetMapping("/catalog/accounts")
	public ResponseEntity<CatalogAccountsResponse> accounts() {
		return ResponseEntity.ok(new CatalogAccountsResponse(
			this.accountRepository.findAll().stream()
				.map(this.catalogAccountResponseMapper::map)
				.toList()
		));
	}

	@GetMapping("/catalog/products")
	public ResponseEntity<CatalogProductsResponse> products() {
		return ResponseEntity.ok(new CatalogProductsResponse(
			this.productRepository.findAll().stream()
				.map(this.catalogProductResponseMapper::map)
				.toList()
		));
	}

	@GetMapping("/catalog/category-groups")
	public ResponseEntity<CatalogCategoryGroupsResponse> categoryGroups() {
		return ResponseEntity.ok(new CatalogCategoryGroupsResponse(
			this.categoryGroupRepository.findAll().stream()
				.map(this.catalogCategoryGroupResponseMapper::map)
				.toList()
		));
	}

	@GetMapping("/catalog/categories")
	public ResponseEntity<CatalogCategoriesResponse> categories() {
		return ResponseEntity.ok(new CatalogCategoriesResponse(
			this.categoryRepository.findAll().stream()
				.map(this.catalogCategoryResponseMapper::map)
				.toList()
		));
	}

	@GetMapping("/catalog/merchants")
	public ResponseEntity<CatalogMerchantsResponse> merchants() {
		return ResponseEntity.ok(new CatalogMerchantsResponse(
			this.merchantRepository.findAll().stream()
				.map(this.catalogMerchantResponseMapper::map)
				.toList()
		));
	}

	@GetMapping("/catalog/places")
	public ResponseEntity<CatalogPlacesResponse> places() {
		return ResponseEntity.ok(new CatalogPlacesResponse(
			this.placeRepository.findAll().stream()
				.map(this.catalogPlaceResponseMapper::map)
				.toList()
		));
	}

}
