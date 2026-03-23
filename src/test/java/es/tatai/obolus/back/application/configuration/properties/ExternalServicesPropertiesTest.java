package es.tatai.obolus.back.application.configuration.properties;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ExternalServicesPropertiesTest {

	@Test
	void given_values_then_return_them() {
		ExternalServicesProperties properties = new ExternalServicesProperties()
			.setPrediction(new ExternalServicePropertiesBuilder().build(5))
			.setAuth(new AuthPropertiesBuilder().build(2));

		assertEquals(new ExternalServicePropertiesBuilder().build(5), properties.getPrediction());
		assertEquals(new AuthPropertiesBuilder().build(2), properties.getAuth());
	}

}
