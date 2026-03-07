package es.tatai.accounting.back.application.controller.merchant;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class MerchantCreateRequest {

	@NotNull(message = "required")
	@Size(min = 1, max = 128, message = "length")
	@JsonProperty("name")
	private String name;

	@NotNull(message = "required")
	@Size(min = 1, max = 128, message = "length")
	@JsonProperty("label")
	private String label;

}
