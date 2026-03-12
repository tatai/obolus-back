package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class MerchantTest {

	@Test
	void given_values_then_return_them() {
		Merchant merchant = new Merchant(FakeUuid.uuid(4), "::name::", "::label::", FakeClock.dateTime(5));

		assertEquals(FakeUuid.uuid(4), merchant.id());
		assertEquals("::name::", merchant.name());
		assertEquals("::label::", merchant.label());
		assertEquals(FakeClock.dateTime(5), merchant.createdAt());
	}

}
