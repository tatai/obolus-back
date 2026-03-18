package es.tatai.obolus.back.application.controller.product;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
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

	@NotNull(message = "required")
	@Size(min = 1, max = 128, message = "length")
	@JsonProperty("dateFormat")
	private String dateFormat;

	@NotNull(message = "required")
	@Size(min = 1, max = 1, message = "length")
	@JsonProperty("separator")
	private String separator;

}
