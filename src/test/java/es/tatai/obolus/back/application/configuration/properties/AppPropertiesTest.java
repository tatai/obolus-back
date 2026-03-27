package es.tatai.obolus.back.application.configuration.properties;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class AppPropertiesTest {

	@Test
	void given_values_then_return_them() {
		AppProperties properties = new AppProperties()
			.setTransactions(new TransactionsPropertiesBuilder().build(3))
			.setTraining(new TrainingPropertiesBuilder().build(7));

		assertEquals(new TransactionsPropertiesBuilder().build(3), properties.getTransactions());
		assertEquals(new TrainingPropertiesBuilder().build(7), properties.getTraining());
	}

}

