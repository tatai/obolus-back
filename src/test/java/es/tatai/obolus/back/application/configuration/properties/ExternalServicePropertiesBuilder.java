package es.tatai.obolus.back.application.configuration.properties;

import es.tatai.obolus.back.Builder;

public class ExternalServicePropertiesBuilder extends Builder<ExternalServiceProperties> {

	@Override
	public ExternalServiceProperties build(int seed) {
		return new ExternalServiceProperties()
			.setHost("::host-" + seed + "::");
	}
}

