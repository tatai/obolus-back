package es.tatai.accounting.back.application.controller.transaction;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import es.tatai.accounting.back.application.validation.ProductIdIsAvailable;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.UUID;

@Data
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TransactionImportRequest {

	@NotNull(message = "required")
	@ProductIdIsAvailable(message = "not_found")
	@JsonProperty("productId")
	private UUID productId;

	@NotNull(message = "required")
	@JsonProperty("file")
	private String file;

}

