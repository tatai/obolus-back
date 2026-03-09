package es.tatai.accounting.back.application.controller.merchant;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class MerchantResponseTest {

	@Test
	void given_values_then_return_them() {
		MerchantResponse response = new MerchantResponse(
			FakeUuid.uuid(7),
			"::name::",
			"::label::",
			FakeClock.dateTime(3)
		);

		assertEquals(FakeUuid.uuid(7), response.id());
		assertEquals("::name::", response.name());
		assertEquals("::label::", response.label());
		assertEquals(FakeClock.dateTime(3), response.createdAt());
	}

}
