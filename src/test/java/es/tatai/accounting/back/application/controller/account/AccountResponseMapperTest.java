package es.tatai.accounting.back.application.controller.account;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.Account;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class AccountResponseMapperTest {

	@InjectMocks
	private AccountResponseMapper mapper;

	@Test
	void given_input_then_map_values() {
		AccountResponse response = this.mapper.map(
			new Account(FakeUuid.uuid(7), "::name::", FakeClock.dateTime(3))
		);

		assertEquals(new AccountResponse(FakeUuid.uuid(7), "::name::"), response);
	}

}

