package es.tatai.obolus.back.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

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
			'c',
			Optional.empty()
		);

		assertEquals(5, projectFileConfiguration.startRow());
		assertEquals(2, projectFileConfiguration.dateColumn());
		assertEquals(8, projectFileConfiguration.textColumn());
		assertEquals(6, projectFileConfiguration.amountColumn());
		assertEquals('c', projectFileConfiguration.separator());
		assertEquals(Optional.empty(), projectFileConfiguration.feeColumn());
	}

}