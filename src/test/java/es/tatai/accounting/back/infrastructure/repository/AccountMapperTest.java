package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.Account;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class AccountMapperTest {

	@InjectMocks
	private AccountMapper mapper;

	@Test
	void given_input_then_map_values() {
		Account account = this.mapper.map(
			new AccountEntity()
				.setId(FakeUuid.uuid(7))
				.setName("::name::")
				.setCreatedAt(FakeClock.dateTime(3))
		);

		assertEquals(new Account(FakeUuid.uuid(7), "::name::", FakeClock.dateTime(3)), account);
	}

}
