package es.tatai.accounting.back.infrastructure.entity;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ProductEntityTest {

	@Test
	void given_values_then_return_them() {
		ProductEntity product = new ProductEntity()
			.setId(FakeUuid.uuid(5))
			.setName("::name::")
			.setAccountId(FakeUuid.uuid(7))
			.setFileType("::file-type::")
			.setFileConfiguration("::file-configuration::")
			.setCreatedAt(FakeClock.dateTime(8));

		assertEquals(FakeUuid.uuid(5), product.getId());
		assertEquals("::name::", product.getName());
		assertEquals(FakeUuid.uuid(7), product.getAccountId());
		assertEquals(Optional.of("::file-type::"), product.getFileType());
		assertEquals(Optional.of("::file-configuration::"), product.getFileConfiguration());
		assertEquals(FakeClock.dateTime(8), product.getCreatedAt());
	}

	@Test
	void given_values_when_optional_are_not_set_then_return_empty() {
		ProductEntity entity = new ProductEntityBuilder().build(7).setFileType(null).setFileConfiguration(null);

		assertEquals(Optional.empty(), entity.getFileType());
		assertEquals(Optional.empty(), entity.getFileConfiguration());
	}

}

