package es.tatai.obolus.back.application.configuration.properties;

import es.tatai.obolus.back.Builder;

public class AuthPropertiesBuilder extends Builder<AuthProperties> {

	@Override
	public AuthProperties build(int seed) {
		return new AuthProperties()
			.setBaseUrl("::base-url-" + seed + "::")
			.setPermissionsPath("::permissions-path-" + seed + "::");
	}

}
