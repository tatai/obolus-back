package es.tatai.accounting.back.application.configuration.converter;

import es.tatai.accounting.back.application.exception.ResourceNotFoundByConverterException;
import es.tatai.accounting.back.domain.model.Category;
import es.tatai.accounting.back.domain.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.Nullable;

import java.util.UUID;

@Configuration
@RequiredArgsConstructor
public class CategoryConverter implements Converter<String, Category> {

	private final CategoryRepository categoryRepository;

	@Nullable
	@Override
	public Category convert(String idAsString) {
		UUID id;
		try {
			id = UUID.fromString(idAsString);
		} catch (IllegalArgumentException exception) {
			throw new ResourceNotFoundByConverterException();
		}

		return this.categoryRepository.find(id).orElseThrow(ResourceNotFoundByConverterException::new);
	}

}

