package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.domain.model.AccountBuilder;
import es.tatai.accounting.back.domain.model.CategoryBuilder;
import es.tatai.accounting.back.domain.model.CategoryGroupBuilder;
import es.tatai.accounting.back.domain.model.MerchantBuilder;
import es.tatai.accounting.back.domain.model.PlaceBuilder;
import es.tatai.accounting.back.domain.model.ProductBuilder;
import es.tatai.accounting.back.domain.repository.AccountRepository;
import es.tatai.accounting.back.domain.repository.CategoryGroupRepository;
import es.tatai.accounting.back.domain.repository.CategoryRepository;
import es.tatai.accounting.back.domain.repository.MerchantRepository;
import es.tatai.accounting.back.domain.repository.PlaceRepository;
import es.tatai.accounting.back.domain.repository.ProductRepository;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CatalogControllerTest {

	@Nested
	class Accounts {

		@InjectMocks
		private CatalogController controller;

		@Mock
		private AccountRepository accountRepository;

		@Mock
		private CatalogAccountResponseMapper catalogAccountResponseMapper;

		@Test
		void given_accounts_then_request_repository() {
			this.controller.accounts();

			verify(this.accountRepository).findAll();
		}

		@Test
		void given_accounts_then_map_them() {
			when(this.accountRepository.findAll())
				.thenReturn(Arrays.asList(
					new AccountBuilder().build(3),
					new AccountBuilder().build(7)
				));

			this.controller.accounts();

			verify(this.catalogAccountResponseMapper).map(new AccountBuilder().build(3));
			verify(this.catalogAccountResponseMapper).map(new AccountBuilder().build(7));
		}

		@Test
		void given_accounts_then_return_them() {
			when(this.accountRepository.findAll())
				.thenReturn(new AccountBuilder().buildList(3));
			when(this.catalogAccountResponseMapper.map(any()))
				.thenReturn(new CatalogAccountResponseBuilder().build(5))
				.thenReturn(new CatalogAccountResponseBuilder().build(1))
				.thenReturn(new CatalogAccountResponseBuilder().build(9));

			ResponseEntity<CatalogAccountsResponse> response = this.controller.accounts();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new CatalogAccountsResponse(
					Arrays.asList(
						new CatalogAccountResponseBuilder().build(5),
						new CatalogAccountResponseBuilder().build(1),
						new CatalogAccountResponseBuilder().build(9)
					)
				),
				response.getBody()
			);
		}
	}

	@Nested
	class CategoryGroups {

		@InjectMocks
		private CatalogController controller;

		@Mock
		private CategoryGroupRepository categoryGroupRepository;

		@Mock
		private CatalogCategoryGroupResponseMapper catalogCategoryGroupResponseMapper;

		@Test
		void given_category_groups_then_request_repository() {
			this.controller.categoryGroups();

			verify(this.categoryGroupRepository).findAll();
		}

		@Test
		void given_category_groups_then_map_them() {
			when(this.categoryGroupRepository.findAll())
				.thenReturn(Arrays.asList(
					new CategoryGroupBuilder().build(4),
					new CategoryGroupBuilder().build(6),
					new CategoryGroupBuilder().build(2)
				));

			this.controller.categoryGroups();

			verify(this.catalogCategoryGroupResponseMapper).map(new CategoryGroupBuilder().build(4));
			verify(this.catalogCategoryGroupResponseMapper).map(new CategoryGroupBuilder().build(6));
			verify(this.catalogCategoryGroupResponseMapper).map(new CategoryGroupBuilder().build(2));
		}

		@Test
		void given_category_groups_then_return_them() {
			when(this.categoryGroupRepository.findAll())
				.thenReturn(new CategoryGroupBuilder().buildList(1));
			when(this.catalogCategoryGroupResponseMapper.map(any()))
				.thenReturn(new CatalogCategoryGroupResponseBuilder().build(8));

			ResponseEntity<CatalogCategoryGroupsResponse> response = this.controller.categoryGroups();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new CatalogCategoryGroupsResponse(
					Arrays.asList(
						new CatalogCategoryGroupResponseBuilder().build(8)
					)
				),
				response.getBody()
			);
		}
	}

	@Nested
	class Categories {

		@InjectMocks
		private CatalogController controller;

		@Mock
		private CategoryRepository categoryRepository;

		@Mock
		private CatalogCategoryResponseMapper catalogCategoryResponseMapper;

		@Test
		void given_categories_then_request_repository() {
			this.controller.categories();

			verify(this.categoryRepository).findAll();
		}

		@Test
		void given_categories_then_map_them() {
			when(this.categoryRepository.findAll())
				.thenReturn(Arrays.asList(
					new CategoryBuilder().build(9),
					new CategoryBuilder().build(1)
				));

			this.controller.categories();

			verify(this.catalogCategoryResponseMapper).map(new CategoryBuilder().build(9));
			verify(this.catalogCategoryResponseMapper).map(new CategoryBuilder().build(1));
		}

		@Test
		void given_categories_then_return_them() {
			when(this.categoryRepository.findAll())
				.thenReturn(new CategoryBuilder().buildList(4));
			when(this.catalogCategoryResponseMapper.map(any()))
				.thenReturn(new CatalogCategoryResponseBuilder().build(3))
				.thenReturn(new CatalogCategoryResponseBuilder().build(7))
				.thenReturn(new CatalogCategoryResponseBuilder().build(5))
				.thenReturn(new CatalogCategoryResponseBuilder().build(2));

			ResponseEntity<CatalogCategoriesResponse> response = this.controller.categories();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new CatalogCategoriesResponse(
					Arrays.asList(
						new CatalogCategoryResponseBuilder().build(3),
						new CatalogCategoryResponseBuilder().build(7),
						new CatalogCategoryResponseBuilder().build(5),
						new CatalogCategoryResponseBuilder().build(2)
					)
				),
				response.getBody()
			);
		}
	}

	@Nested
	class Products {

		@InjectMocks
		private CatalogController controller;

		@Mock
		private ProductRepository productRepository;

		@Mock
		private CatalogProductResponseMapper catalogProductResponseMapper;

		@Test
		void given_products_then_request_repository() {
			this.controller.products();

			verify(this.productRepository).findAll();
		}

		@Test
		void given_products_then_map_them() {
			when(this.productRepository.findAll())
				.thenReturn(Arrays.asList(
					new ProductBuilder().build(6),
					new ProductBuilder().build(4)
				));

			this.controller.products();

			verify(this.catalogProductResponseMapper).map(new ProductBuilder().build(6));
			verify(this.catalogProductResponseMapper).map(new ProductBuilder().build(4));
		}

		@Test
		void given_products_then_return_them() {
			when(this.productRepository.findAll())
				.thenReturn(new ProductBuilder().buildList(2));
			when(this.catalogProductResponseMapper.map(any()))
				.thenReturn(new CatalogProductResponseBuilder().build(8))
				.thenReturn(new CatalogProductResponseBuilder().build(1));

			ResponseEntity<CatalogProductsResponse> response = this.controller.products();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new CatalogProductsResponse(
					Arrays.asList(
						new CatalogProductResponseBuilder().build(8),
						new CatalogProductResponseBuilder().build(1)
					)
				),
				response.getBody()
			);
		}
	}

	@Nested
	class Merchants {

		@InjectMocks
		private CatalogController controller;

		@Mock
		private MerchantRepository merchantRepository;

		@Mock
		private CatalogMerchantResponseMapper catalogMerchantResponseMapper;

		@Test
		void given_merchants_then_request_repository() {
			this.controller.merchants();

			verify(this.merchantRepository).findAll();
		}

		@Test
		void given_merchants_then_map_them() {
			when(this.merchantRepository.findAll())
				.thenReturn(Arrays.asList(
					new MerchantBuilder().build(5),
					new MerchantBuilder().build(2)
				));

			this.controller.merchants();

			verify(this.catalogMerchantResponseMapper).map(new MerchantBuilder().build(5));
			verify(this.catalogMerchantResponseMapper).map(new MerchantBuilder().build(2));
		}

		@Test
		void given_merchants_then_return_them() {
			when(this.merchantRepository.findAll())
				.thenReturn(new MerchantBuilder().buildList(4));
			when(this.catalogMerchantResponseMapper.map(any()))
				.thenReturn(new CatalogMerchantResponseBuilder().build(9))
				.thenReturn(new CatalogMerchantResponseBuilder().build(3))
				.thenReturn(new CatalogMerchantResponseBuilder().build(7))
				.thenReturn(new CatalogMerchantResponseBuilder().build(6));

			ResponseEntity<CatalogMerchantsResponse> response = this.controller.merchants();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new CatalogMerchantsResponse(
					Arrays.asList(
						new CatalogMerchantResponseBuilder().build(9),
						new CatalogMerchantResponseBuilder().build(3),
						new CatalogMerchantResponseBuilder().build(7),
						new CatalogMerchantResponseBuilder().build(6)
					)
				),
				response.getBody()
			);
		}
	}

	@Nested
	class Places {

		@InjectMocks
		private CatalogController controller;

		@Mock
		private PlaceRepository placeRepository;

		@Mock
		private CatalogPlaceResponseMapper catalogPlaceResponseMapper;

		@Test
		void given_places_then_request_repository() {
			this.controller.places();

			verify(this.placeRepository).findAll();
		}

		@Test
		void given_places_then_map_them() {
			when(this.placeRepository.findAll())
				.thenReturn(Arrays.asList(
					new PlaceBuilder().build(1),
					new PlaceBuilder().build(4),
					new PlaceBuilder().build(8)
				));

			this.controller.places();

			verify(this.catalogPlaceResponseMapper).map(new PlaceBuilder().build(1));
			verify(this.catalogPlaceResponseMapper).map(new PlaceBuilder().build(4));
			verify(this.catalogPlaceResponseMapper).map(new PlaceBuilder().build(8));
		}

		@Test
		void given_places_then_return_them() {
			when(this.placeRepository.findAll())
				.thenReturn(new PlaceBuilder().buildList(3));
			when(this.catalogPlaceResponseMapper.map(any()))
				.thenReturn(new CatalogPlaceResponseBuilder().build(5))
				.thenReturn(new CatalogPlaceResponseBuilder().build(2))
				.thenReturn(new CatalogPlaceResponseBuilder().build(6));

			ResponseEntity<CatalogPlacesResponse> response = this.controller.places();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new CatalogPlacesResponse(
					Arrays.asList(
						new CatalogPlaceResponseBuilder().build(5),
						new CatalogPlaceResponseBuilder().build(2),
						new CatalogPlaceResponseBuilder().build(6)
					)
				),
				response.getBody()
			);
		}
	}

}
