package es.tatai.obolus.back.application.configuration.properties;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class TransactionsPropertiesTest {

	@Test
	void given_values_then_return_them() {
		TransactionsProperties properties = new TransactionsProperties().setPageSize(50);

		assertEquals(50, properties.getPageSize());
	}

}

