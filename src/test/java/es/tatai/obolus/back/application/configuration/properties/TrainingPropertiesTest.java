package es.tatai.obolus.back.application.configuration.properties;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class TrainingPropertiesTest {

	@Test
	void given_values_then_return_them() {
		TrainingProperties properties = new TrainingProperties()
			.setMaxNamesRepetitions(40)
			.setMaxCategoriesRepetitions(25);

		assertEquals(40, properties.getMaxNamesRepetitions());
		assertEquals(25, properties.getMaxCategoriesRepetitions());
	}

}
