package es.tatai.accounting.back.application.controller.product;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.application.controller.account.AccountResponse;
import es.tatai.accounting.back.application.controller.account.AccountResponseMapper;
import es.tatai.accounting.back.domain.model.Account;
import es.tatai.accounting.back.domain.model.Product;
import es.tatai.accounting.back.domain.model.ProductBuilder;
import es.tatai.accounting.back.domain.repository.ProductRepository;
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
class ProductControllerTest {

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
				new ProductBuilder().build(8),
				new ProductBuilder().build(6)
			));

		this.controller.list();

		verify(this.accountResponseMapper).map(new ProductBuilder().build(8).account());
		verify(this.accountResponseMapper).map(new ProductBuilder().build(6).account());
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



