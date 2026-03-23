package es.tatai.obolus.back.application.configuration.security;

import es.tatai.security.configuration.url.UrlSecurityConfigurer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;

public class AccountingUrlSecurityConfigurer implements UrlSecurityConfigurer {

	@Override
	public AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry configure(
		AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry urlRegistry
	) {
		return urlRegistry
			.requestMatchers("/ping").permitAll()
			.anyRequest().authenticated();
	}

}
