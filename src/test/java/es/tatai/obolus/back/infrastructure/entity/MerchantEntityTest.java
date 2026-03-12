package es.tatai.obolus.back.infrastructure.entity;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class MerchantEntityTest {

	@Test
	void given_values_then_return_them() {
		MerchantEntity merchant = new MerchantEntity()
			.setId(FakeUuid.uuid(5))
			.setName("::name::")
			.setLabel("::label::")
			.setCreatedAt(FakeClock.dateTime(8));

		assertEquals(FakeUuid.uuid(5), merchant.getId());
		assertEquals("::name::", merchant.getName());
		assertEquals("::label::", merchant.getLabel());
		assertEquals(FakeClock.dateTime(8), merchant.getCreatedAt());
	}

}
