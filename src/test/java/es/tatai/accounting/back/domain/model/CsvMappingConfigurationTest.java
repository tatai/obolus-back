package es.tatai.accounting.back.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CsvMappingConfigurationTest {

	@Test
	void given_values_then_return_them() {
		CsvMappingConfiguration configuration = new CsvMappingConfiguration(1, 0, "yyyy-MM-dd", 2, 4, ';');

		assertEquals(1, configuration.startRow());
		assertEquals(0, configuration.dateColumn());
		assertEquals("yyyy-MM-dd", configuration.dateFormat());
		assertEquals(2, configuration.textColumn());
		assertEquals(4, configuration.amountColumn());
		assertEquals(';', configuration.separator());
	}

	@Test
	void given_default_configuration_then_return_expected_values() {
		CsvMappingConfiguration configuration = CsvMappingConfiguration.defaultConfiguration();

		assertEquals(1, configuration.startRow());
		assertEquals(0, configuration.dateColumn());
		assertEquals("yyyy-MM-dd", configuration.dateFormat());
		assertEquals(2, configuration.textColumn());
		assertEquals(4, configuration.amountColumn());
		assertEquals(';', configuration.separator());
	}

}



