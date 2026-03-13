package es.tatai.obolus.back.application.configuration.properties;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class TransactionsProperties {

	@NotNull(message = "Page size is mandatory")
	private Integer pageSize;

}

