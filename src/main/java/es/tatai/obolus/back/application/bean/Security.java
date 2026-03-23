package es.tatai.obolus.back.application.bean;

import es.tatai.obolus.back.application.configuration.properties.AuthProperties;
import es.tatai.obolus.back.application.configuration.properties.ExternalServicesProperties;
import es.tatai.obolus.back.application.configuration.security.AccountingUrlSecurityConfigurer;
import es.tatai.security.configuration.authorization.AuthorizationService;
import es.tatai.security.configuration.url.UrlSecurityConfigurer;
import es.tatai.security.provider.keycloak.KeycloakAuthorizationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class Security {

	@Bean
	public AuthorizationService authorizationService(ExternalServicesProperties properties) {
		AuthProperties authProperties = properties.getAuth();

		return new KeycloakAuthorizationService(
			RestClient.create(authProperties.getBaseUrl()),
			authProperties.getPermissionsPath()
		);
	}

	@Bean
	public UrlSecurityConfigurer urlSecurityConfigurer() {
		return new AccountingUrlSecurityConfigurer();
	}

}
