package es.tatai.obolus.back.application.controller.product;

import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.model.ProductConfiguration;
import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProductFileConfigurationResponseMapperTest {

	private final ProductFileConfigurationResponseMapper mapper = new ProductFileConfigurationResponseMapper();

	@Test
	void given_product_configuration_then_map_product_id() {
		ProductFileConfigurationResponse response = this.mapper.map(
			new ProductConfiguration(
				FakeUuid.uuid(3),
				"csv",
				new ProjectFileConfiguration(1, 2, 3, 4, 'S', Optional.empty())
			)
		);

		assertEquals(FakeUuid.uuid(3), response.productId());
	}

	@Test
	void given_product_configuration_then_map_file_type() {
		ProductFileConfigurationResponse response = this.mapper.map(
			new ProductConfiguration(
				FakeUuid.uuid(7),
				"xlsx",
				new ProjectFileConfiguration(5, 6, 7, 8, 'T', Optional.empty())
			)
		);

		assertEquals("xlsx", response.type());
	}

	@Test
	void given_product_configuration_then_map_file_configuration() {
		ProductFileConfigurationResponse response = this.mapper.map(
			new ProductConfiguration(
				FakeUuid.uuid(9),
				"csv",
				new ProjectFileConfiguration(2, 4, 6, 8, 'W', Optional.empty())
			)
		);

		assertEquals(
			new ProjectFileConfigurationResponse(2, 4, 6, 8, 'W', null),
			response.configuration()
		);
	}

}
