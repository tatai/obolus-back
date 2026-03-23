package es.tatai.obolus.back.application.configuration.properties;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.annotation.Validated;

@Configuration
@ConfigurationProperties(prefix = "external-services")
@Validated
@Data
@Accessors(chain = true)
public class ExternalServicesProperties {

	@NotNull(message = "Prediction API configuration is mandatory")
	private ExternalServiceProperties prediction;

	@NotNull(message = "Auth configuration is mandatory")
	private AuthProperties auth;

}