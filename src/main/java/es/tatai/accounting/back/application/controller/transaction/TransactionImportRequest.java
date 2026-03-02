package es.tatai.accounting.back.application.controller.transaction;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import es.tatai.accounting.back.application.validation.ProductIsAvailable;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.UUID;

@Data
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TransactionImportRequest {

	@NotNull(message = "required")
	@ProductIsAvailable(message = "invalid")
	private UUID productId;

	@NotNull(message = "required")
	private String file;

}

