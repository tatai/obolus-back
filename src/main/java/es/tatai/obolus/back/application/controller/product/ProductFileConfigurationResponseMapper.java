package es.tatai.obolus.back.application.controller.product;

import es.tatai.obolus.back.domain.model.ProductConfiguration;
import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;

public class ProductFileConfigurationResponseMapper {

	public ProductFileConfigurationResponse map(ProductConfiguration productConfiguration) {
		ProjectFileConfiguration fileConfiguration = productConfiguration.fileConfiguration();

		return new ProductFileConfigurationResponse(
			productConfiguration.productId(),
			productConfiguration.fileType(),
			new ProjectFileConfigurationResponse(
				fileConfiguration.startRow(),
				fileConfiguration.dateColumn(),
				fileConfiguration.textColumn(),
				fileConfiguration.amountColumn(),
				fileConfiguration.separator(),
				fileConfiguration.feeColumn().orElse(null)
			)
		);
	}

}
