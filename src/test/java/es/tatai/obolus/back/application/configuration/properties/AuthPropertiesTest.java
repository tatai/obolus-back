package es.tatai.obolus.back.application.configuration.properties;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class AuthPropertiesTest {

	@Test
	void given_values_then_return_them() {
		AuthProperties properties = new AuthProperties()
			.setBaseUrl("::base-url::")
			.setPermissionsPath("::permissions-path::");

		assertEquals("::base-url::", properties.getBaseUrl());
		assertEquals("::permissions-path::", properties.getPermissionsPath());
	}

}
