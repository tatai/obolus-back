package es.tatai.obolus.back.application.configuration.converter;

import es.tatai.obolus.back.application.exception.ResourceNotFoundByConverterException;
import es.tatai.obolus.back.domain.model.Product;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.Nullable;

import java.util.UUID;

@Configuration
@RequiredArgsConstructor
public class ProductConverter implements Converter<String, Product> {

	private final ProductRepository productRepository;

	@Nullable
	@Override
	public Product convert(String idAsString) {
		UUID id;
		try {
			id = UUID.fromString(idAsString);
		} catch(IllegalArgumentException exception) {
			throw new ResourceNotFoundByConverterException();
		}

		return this.productRepository.find(id).orElseThrow(ResourceNotFoundByConverterException::new);
	}

}

