package es.tatai.obolus.back.domain.use_case.product;

import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.ProductConfiguration;
import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;
import es.tatai.obolus.back.domain.model.UpdateProductFileConfigurationInput;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class UpdateProductFileConfigurationUseCase {

	private static final String XLSX_DEFAULT_DATE_FORMAT = "yyyy-MM-dd";
	private static final char XLSX_DEFAULT_SEPARATOR = ',';

	private final ProductRepository productRepository;

	public ProductConfiguration execute(
		UUID id,
		String fileType,
		UpdateProductFileConfigurationInput input
	) throws ResourceUpdateException, ResourceNotAvailableException {
		String dateFormat = "csv".equals(fileType) ? input.dateFormat() : XLSX_DEFAULT_DATE_FORMAT;
		char separator = "csv".equals(fileType) ? input.separator().charAt(0) : XLSX_DEFAULT_SEPARATOR;

		return this.productRepository.updateConfiguration(
			id,
			fileType,
			new ProjectFileConfiguration(
				input.startRow(),
				input.dateColumn(),
				input.textColumn(),
				input.amountColumn(),
				dateFormat,
				separator
			)
		);
	}

}
