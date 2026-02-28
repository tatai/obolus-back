package es.tatai.accounting.back.application.controller.product;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.application.controller.account.AccountResponse;
import es.tatai.accounting.back.application.controller.account.AccountResponseBuilder;
import es.tatai.accounting.back.application.controller.account.AccountResponseMapper;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.model.Account;
import es.tatai.accounting.back.domain.model.AccountBuilder;
import es.tatai.accounting.back.domain.model.Product;
import es.tatai.accounting.back.domain.model.ProductBuilder;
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
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

	@Nested
	class ListProducts {

		@InjectMocks
		private ProductController controller;

		@Mock
		private ProductRepository productRepository;

		@Mock
		private AccountResponseMapper accountResponseMapper;

		@Test
		void given_request_then_load_products() {
			this.controller.list();

			verify(this.productRepository).findAll();
		}

		@Test
		void given_request_when_products_are_loaded_then_map_accounts() {
			when(this.productRepository.findAll())
				.thenReturn(Arrays.asList(
					new Product(
						FakeUuid.uuid(8),
						"::product-name-1::",
						new AccountBuilder().build(3),
						FakeClock.dateTime(7)
					),
					new Product(
						FakeUuid.uuid(6),
						"::product-name-2::",
						new AccountBuilder().build(4),
						FakeClock.dateTime(5)
					)
				));

			this.controller.list();

			verify(this.accountResponseMapper).map(new AccountBuilder().build(3));
			verify(this.accountResponseMapper).map(new AccountBuilder().build(4));
		}

		@Test
		void given_request_when_products_are_available_then_return_them() {
			when(this.productRepository.findAll())
				.thenReturn(Arrays.asList(
					new Product(
						FakeUuid.uuid(8),
						"::product-name-1::",
						new Account(FakeUuid.uuid(3), "::account-name-1::", FakeClock.dateTime(1)),
						FakeClock.dateTime(7)
					),
					new Product(
						FakeUuid.uuid(6),
						"::product-name-2::",
						new Account(FakeUuid.uuid(4), "::account-name-2::", FakeClock.dateTime(2)),
						FakeClock.dateTime(5)
					)
				));
			when(this.accountResponseMapper.map(any()))
				.thenReturn(new AccountResponse(FakeUuid.uuid(3), "::account-name-1::"))
				.thenReturn(new AccountResponse(FakeUuid.uuid(4), "::account-name-2::"));

			ResponseEntity<ProductListResponse> response = this.controller.list();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new ProductListResponse(
					Arrays.asList(
						new ProductResponse(
							FakeUuid.uuid(8),
							"::product-name-1::",
							new AccountResponse(FakeUuid.uuid(3), "::account-name-1::")
						),
						new ProductResponse(
							FakeUuid.uuid(6),
							"::product-name-2::",
							new AccountResponse(FakeUuid.uuid(4), "::account-name-2::")
						)
					)
				),
				response.getBody()
			);
		}
	}

	@Nested
	class Create {

		@InjectMocks
		private ProductController controller;

		@Mock
		private ProductRepository productRepository;

		@Mock
		private AccountResponseMapper accountResponseMapper;

		@Test
		void given_request_then_create_product() throws ResourceCreateException {
			when(this.productRepository.create(any(), any())).thenReturn(new ProductBuilder().build(2));

			this.controller.create(new ProductCreateRequest().setName("::name::").setAccountId(FakeUuid.uuid(5)));

			verify(this.productRepository).create("::name::", FakeUuid.uuid(5));
		}

		@Test
		void given_request_when_product_is_created_then_map_account() throws ResourceCreateException {
			when(this.productRepository.create(any(), any())).thenReturn(new ProductBuilder().build(7));

			this.controller.create(new ProductCreateRequestBuilder().build(6));

			verify(this.accountResponseMapper).map(new ProductBuilder().build(7).account());
		}

		@Test
		void given_request_when_product_is_ready_then_return_it() throws ResourceCreateException {
			when(this.productRepository.create(any(), any())).thenReturn(
				new Product(
					FakeUuid.uuid(2),
					"::product-name::",
					new Account(FakeUuid.uuid(5), "::account-name::", FakeClock.dateTime(1)),
					FakeClock.dateTime(3)
				)
			);
			when(this.accountResponseMapper.map(any())).thenReturn(new AccountResponseBuilder().build(5));

			ResponseEntity<ProductResponse> response = this.controller.create(new ProductCreateRequestBuilder().build(6));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new ProductResponse(
					FakeUuid.uuid(2),
					"::product-name::",
					new AccountResponseBuilder().build(5)
				),
				response.getBody()
			);
		}

		@Test
		void given_request_when_product_creation_throws_error_then_expect_error() throws ResourceCreateException {
			when(this.productRepository.create(any(), any())).thenThrow(ResourceCreateException.class);

			assertThrows(
				ResourceCreateException.class,
				() -> this.controller.create(new ProductCreateRequestBuilder().build(6))
			);
		}
	}

}



