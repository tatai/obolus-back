package es.tatai.obolus.back.application.controller.product;

import es.tatai.obolus.back.Builder;

public class ProductFileConfigurationRequestBuilder extends Builder<ProductFileConfigurationRequest> {

	@Override
	public ProductFileConfigurationRequest build(int seed) {
		ProductFileConfigurationRequest request = new ProductFileConfigurationRequest()
			.setFileType(seed % 2 == 0 ? "csv" : "xlsx")
			.setStartRow(seed)
			.setDateColumn(seed + 1)
			.setTextColumn(seed + 2)
			.setAmountColumn(seed + 3);
		if (seed % 2 == 0) {
			request.setDateFormat("::date-format-" + seed + "::");
			request.setSeparator(String.valueOf((char) ('A' + (seed % 26))));
		}
		return request;
	}

}
