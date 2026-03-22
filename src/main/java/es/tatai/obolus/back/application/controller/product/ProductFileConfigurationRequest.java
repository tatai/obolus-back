package es.tatai.obolus.back.application.controller.product;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import es.tatai.obolus.back.application.validation.ValidProductFileConfiguration;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
@ValidProductFileConfiguration
public class ProductFileConfigurationRequest {

	@NotNull(message = "required")
	@Pattern(regexp = "^(csv|xlsx)$", message = "format")
	@JsonProperty("type")
	private String fileType;

	@NotNull(message = "required")
	@Min(value = 0, message = "min")
	@JsonProperty("startRow")
	private Integer startRow;

	@NotNull(message = "required")
	@Min(value = 0, message = "min")
	@JsonProperty("dateColumn")
	private Integer dateColumn;

	@NotNull(message = "required")
	@Min(value = 0, message = "min")
	@JsonProperty("textColumn")
	private Integer textColumn;

	@NotNull(message = "required")
	@Min(value = 0, message = "min")
	@JsonProperty("amountColumn")
	private Integer amountColumn;

	@JsonProperty("dateFormat")
	private String dateFormat;

	@JsonProperty("separator")
	private String separator;

}
