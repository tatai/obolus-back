package es.tatai.obolus.back.application.configuration.properties;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.validation.annotation.Validated;

@Data
@Accessors(chain = true)
@Validated
public class AuthProperties {

	@NotNull(message = "Base URL is mandatory")
	private String baseUrl;

	@NotNull(message = "Permissions path is mandatory")
	private String permissionsPath;

}
