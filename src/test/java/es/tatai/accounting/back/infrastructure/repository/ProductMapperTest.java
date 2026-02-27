package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.Account;
import es.tatai.accounting.back.domain.model.AccountBuilder;
import es.tatai.accounting.back.domain.model.Product;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity;
import es.tatai.accounting.back.infrastructure.entity.AccountEntityBuilder;
import es.tatai.accounting.back.infrastructure.entity.ProductEntity;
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
class ProductMapperTest {

	@InjectMocks
	private ProductMapper mapper;

	@Mock
	private AccountMapper accountMapper;

	@Test
	void given_input_then_map_account() {
		this.mapper.map(
			new ProductEntity()
				.setId(FakeUuid.uuid(7))
				.setName("::name::")
				.setAccountId(FakeUuid.uuid(4))
				.setCreatedAt(FakeClock.dateTime(3)),
			new AccountEntity()
				.setId(FakeUuid.uuid(4))
				.setName("::account-name::")
				.setCreatedAt(FakeClock.dateTime(2))
		);

		verify(this.accountMapper).map(
			new AccountEntity()
				.setId(FakeUuid.uuid(4))
				.setName("::account-name::")
				.setCreatedAt(FakeClock.dateTime(2))
		);
	}

	@Test
	void given_input_then_map_values() {
		when(this.accountMapper.map(any())).thenReturn(new AccountBuilder().build(5));

		Product product = this.mapper.map(
			new ProductEntity()
				.setId(FakeUuid.uuid(7))
				.setName("::name::")
				.setAccountId(FakeUuid.uuid(4))
				.setCreatedAt(FakeClock.dateTime(3)),
			new AccountEntityBuilder().build(2)
		);

		assertEquals(
			new Product(FakeUuid.uuid(7), "::name::", new AccountBuilder().build(5), FakeClock.dateTime(3)),
			product
		);
	}

}


