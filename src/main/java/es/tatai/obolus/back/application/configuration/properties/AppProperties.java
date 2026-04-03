package es.tatai.obolus.back.application.configuration.properties;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.annotation.Validated;

@Configuration
@ConfigurationProperties(prefix = "app")
@Validated
@Data
@Accessors(chain = true)
public class AppProperties {

	@NotNull(message = "Transactions configuration is mandatory")
	private TransactionsProperties transactions;

	@NotNull(message = "Merchants configuration is mandatory")
	private MerchantsProperties merchants;

	@NotNull(message = "Training configuration is mandatory")
	private TrainingProperties training;

}

