package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class AccountTest {

	@Test
	void given_values_then_return_them() {
		Account account = new Account(FakeUuid.uuid(4), "::name::", FakeClock.dateTime(5));

		assertEquals(FakeUuid.uuid(4), account.id());
		assertEquals("::name::", account.name());
		assertEquals(FakeClock.dateTime(5), account.createdAt());
	}

}
