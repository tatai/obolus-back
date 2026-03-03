package es.tatai.accounting.back.application.controller.product;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import es.tatai.accounting.back.application.validation.AccountIsAvailable;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.UUID;

@Data
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductCreateRequest {

	@NotNull(message = "required")
	@Size(min = 1, max = 128, message = "length")
	@JsonProperty("name")
	private String name;

	@NotNull(message = "required")
	@AccountIsAvailable(message = "invalid")
	@JsonProperty("accountId")
	private UUID accountId;

}



