package es.tatai.accounting.back.application.configuration.properties;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.validation.annotation.Validated;

@Data
@Accessors(chain = true)
@Validated
public class ExternalServiceProperties {

	@NotNull(message = "Host is mandatory")
	private String host;

}
