package es.tatai.accounting.back.application.controller.product;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.application.controller.account.AccountResponseBuilder;
import es.tatai.accounting.back.application.controller.account.AccountResponseMapper;
import es.tatai.accounting.back.domain.model.AccountBuilder;
import es.tatai.accounting.back.domain.model.Product;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductResponseMapperTest {

	@InjectMocks
	private ProductResponseMapper mapper;

	@Mock
	private AccountResponseMapper accountResponseMapper;

	@Test
	void given_input_then_map_account() {
		this.mapper.map(
			new Product(
				FakeUuid.uuid(7),
				"::product-name::",
				new AccountBuilder().build(4),
				FakeClock.dateTime(3)
			)
		);

		verify(this.accountResponseMapper).map(new AccountBuilder().build(4));
	}

	@Test
	void given_input_then_map_values() {
		when(this.accountResponseMapper.map(any())).thenReturn(new AccountResponseBuilder().build(5));

		ProductResponse response = this.mapper.map(
			new Product(
				FakeUuid.uuid(7),
				"::product-name::",
				new AccountBuilder().build(4),
				FakeClock.dateTime(3)
			)
		);

		assertEquals(
			new ProductResponse(FakeUuid.uuid(7), "::product-name::", new AccountResponseBuilder().build(5)),
			response
		);
	}

}

