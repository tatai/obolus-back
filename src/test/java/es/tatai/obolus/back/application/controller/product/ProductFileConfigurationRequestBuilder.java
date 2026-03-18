package es.tatai.obolus.back.application.controller.product;

import es.tatai.obolus.back.Builder;

public class ProductFileConfigurationRequestBuilder extends Builder<ProductFileConfigurationRequest> {

	@Override
	public ProductFileConfigurationRequest build(int seed) {
		return new ProductFileConfigurationRequest()
			.setFileType(seed % 2 == 0 ? "csv" : "xlsx")
			.setStartRow(seed)
			.setDateColumn(seed + 1)
			.setTextColumn(seed + 2)
			.setAmountColumn(seed + 3)
			.setDateFormat("::date-format-" + seed + "::")
			.setSeparator(String.valueOf((char) ('A' + (seed % 26))));
	}

}
