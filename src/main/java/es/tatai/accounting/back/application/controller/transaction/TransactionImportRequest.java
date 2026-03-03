package es.tatai.accounting.back.application.controller.transaction;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import es.tatai.accounting.back.application.request.ProductOnRequest;
import es.tatai.accounting.back.application.request.ProductOnRequestDeserializer;
import es.tatai.accounting.back.application.validation.ProductIsAvailable;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TransactionImportRequest {

	@JsonDeserialize(using = ProductOnRequestDeserializer.class)
	@NotNull(message = "required")
	@ProductIsAvailable(unavailableMessage = "not_found", invalidMessage = "invalid")
	@JsonProperty("productId")
	private ProductOnRequest product;

	@NotNull(message = "required")
	@JsonProperty("file")
	private String file;

}

