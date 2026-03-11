package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.domain.model.AccountBuilder;
import es.tatai.accounting.back.domain.model.CategoryGroupBuilder;
import es.tatai.accounting.back.domain.model.ProductBuilder;
import es.tatai.accounting.back.domain.repository.AccountRepository;
import es.tatai.accounting.back.domain.repository.CategoryGroupRepository;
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
					new AccountBuilder().build(8),
					new AccountBuilder().build(6)
				));

			this.controller.accounts();

			verify(this.catalogAccountResponseMapper).map(new AccountBuilder().build(8));
			verify(this.catalogAccountResponseMapper).map(new AccountBuilder().build(6));
		}

		@Test
		void given_accounts_then_return_them() {
			when(this.accountRepository.findAll())
				.thenReturn(new AccountBuilder().buildList(2));
			when(this.catalogAccountResponseMapper.map(any()))
				.thenReturn(new CatalogAccountResponseBuilder().build(8))
				.thenReturn(new CatalogAccountResponseBuilder().build(6));

			ResponseEntity<CatalogAccountsResponse> response = this.controller.accounts();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new CatalogAccountsResponse(
					Arrays.asList(
						new CatalogAccountResponseBuilder().build(8),
						new CatalogAccountResponseBuilder().build(6)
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
					new CategoryGroupBuilder().build(8),
					new CategoryGroupBuilder().build(6)
				));

			this.controller.categoryGroups();

			verify(this.catalogCategoryGroupResponseMapper).map(new CategoryGroupBuilder().build(8));
			verify(this.catalogCategoryGroupResponseMapper).map(new CategoryGroupBuilder().build(6));
		}

		@Test
		void given_category_groups_then_return_them() {
			when(this.categoryGroupRepository.findAll())
				.thenReturn(new CategoryGroupBuilder().buildList(2));
			when(this.catalogCategoryGroupResponseMapper.map(any()))
				.thenReturn(new CatalogCategoryGroupResponseBuilder().build(8))
				.thenReturn(new CatalogCategoryGroupResponseBuilder().build(6));

			ResponseEntity<CatalogCategoryGroupsResponse> response = this.controller.categoryGroups();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new CatalogCategoryGroupsResponse(
					Arrays.asList(
						new CatalogCategoryGroupResponseBuilder().build(8),
						new CatalogCategoryGroupResponseBuilder().build(6)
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
					new ProductBuilder().build(8),
					new ProductBuilder().build(6)
				));

			this.controller.products();

			verify(this.catalogProductResponseMapper).map(new ProductBuilder().build(8));
			verify(this.catalogProductResponseMapper).map(new ProductBuilder().build(6));
		}

		@Test
		void given_products_then_return_them() {
			when(this.productRepository.findAll())
				.thenReturn(new ProductBuilder().buildList(2));
			when(this.catalogProductResponseMapper.map(any()))
				.thenReturn(new CatalogProductResponseBuilder().build(8))
				.thenReturn(new CatalogProductResponseBuilder().build(6));

			ResponseEntity<CatalogProductsResponse> response = this.controller.products();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new CatalogProductsResponse(
					Arrays.asList(
						new CatalogProductResponseBuilder().build(8),
						new CatalogProductResponseBuilder().build(6)
					)
				),
				response.getBody()
			);
		}
	}

}
