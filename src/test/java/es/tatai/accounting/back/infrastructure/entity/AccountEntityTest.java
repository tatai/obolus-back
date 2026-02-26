package es.tatai.accounting.back.infrastructure.entity;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class AccountEntityTest {

	@Test
	void given_values_then_return_them() {
		AccountEntity account = new AccountEntity()
			.setId(FakeUuid.uuid(5))
			.setName("::name::")
			.setCreatedAt(FakeClock.dateTime(8));

		assertEquals(FakeUuid.uuid(5), account.getId());
		assertEquals("::name::", account.getName());
		assertEquals(FakeClock.dateTime(8), account.getCreatedAt());
	}

}