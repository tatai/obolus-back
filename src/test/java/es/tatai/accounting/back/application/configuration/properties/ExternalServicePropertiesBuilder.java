package es.tatai.accounting.back.application.configuration.properties;

import es.tatai.accounting.back.Builder;

public class ExternalServicePropertiesBuilder extends Builder<ExternalServiceProperties> {

	@Override
	public ExternalServiceProperties build(int seed) {
		return new ExternalServiceProperties()
			.setHost("::host-" + seed + "::");
	}
}

