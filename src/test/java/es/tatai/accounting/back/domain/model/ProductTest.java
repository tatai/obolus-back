package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ProductTest {

	@Test
	void given_values_then_return_them() {
		Product product = new Product(
			FakeUuid.uuid(4),
			"::name::",
			new AccountBuilder().build(3),
			FakeClock.dateTime(5)
		);

		assertEquals(FakeUuid.uuid(4), product.id());
		assertEquals("::name::", product.name());
		assertEquals(new AccountBuilder().build(3), product.account());
		assertEquals(FakeClock.dateTime(5), product.createdAt());
	}

}

