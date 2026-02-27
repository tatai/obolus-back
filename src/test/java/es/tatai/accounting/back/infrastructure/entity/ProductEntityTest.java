package es.tatai.accounting.back.infrastructure.entity;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ProductEntityTest {

	@Test
	void given_values_then_return_them() {
		ProductEntity product = new ProductEntity()
			.setId(FakeUuid.uuid(5))
			.setName("::name::")
			.setAccountId(FakeUuid.uuid(7))
			.setCreatedAt(FakeClock.dateTime(8));

		assertEquals(FakeUuid.uuid(5), product.getId());
		assertEquals("::name::", product.getName());
		assertEquals(FakeUuid.uuid(7), product.getAccountId());
		assertEquals(FakeClock.dateTime(8), product.getCreatedAt());
	}

}

