package es.tatai.accounting.back.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ProjectFileConfigurationTest {

	@Test
	void given_values_then_return_them() {
		ProjectFileConfiguration projectFileConfiguration = new ProjectFileConfiguration(
			5,
			2,
			8,
			6,
			"::date-format::",
			'c'
		);

		assertEquals(5, projectFileConfiguration.startRow());
		assertEquals(2, projectFileConfiguration.dateColumn());
		assertEquals(8, projectFileConfiguration.textColumn());
		assertEquals(6, projectFileConfiguration.amountColumn());
		assertEquals("::date-format::", projectFileConfiguration.dateFormat());
		assertEquals('c', projectFileConfiguration.separator());
	}

}