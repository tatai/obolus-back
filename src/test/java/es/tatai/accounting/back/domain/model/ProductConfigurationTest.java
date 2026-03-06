package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ProductConfigurationTest {

	@Test
	void given_values_then_return_them() {
		ProductConfiguration configuration = new ProductConfiguration(
			FakeUuid.uuid(4),
			"::file-type::",
			new ProjectFileConfigurationBuilder().build(8)
		);

		assertEquals(FakeUuid.uuid(4), configuration.productId());
		assertEquals("::file-type::", configuration.fileType());
		assertEquals(new ProjectFileConfigurationBuilder().build(8), configuration.fileConfiguration());
	}

}
