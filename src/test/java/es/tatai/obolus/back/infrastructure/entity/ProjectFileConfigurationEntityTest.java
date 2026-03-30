package es.tatai.obolus.back.infrastructure.entity;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ProjectFileConfigurationEntityTest {

	@Test
	void given_values_then_return_them() {
		ProjectFileConfigurationEntity entity = new ProjectFileConfigurationEntity(
			2,
			7,
			4,
			3,
			'a',
			null
		);

		assertEquals(2, entity.startRow());
		assertEquals(7, entity.dateColumn());
		assertEquals(4, entity.textColumn());
		assertEquals(3, entity.amountColumn());
		assertEquals('a', entity.separator());
		assertEquals(null, entity.feeColumn());
	}

}