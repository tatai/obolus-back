package es.tatai.accounting.back.application.configuration.converter;

import es.tatai.accounting.back.application.exception.ResourceNotFoundByConverterException;
import es.tatai.accounting.back.domain.model.CategoryGroup;
import es.tatai.accounting.back.domain.repository.CategoryGroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.Nullable;

import java.util.UUID;

@Configuration
@RequiredArgsConstructor
public class CategoryGroupConverter implements Converter<String, CategoryGroup> {

	private final CategoryGroupRepository categoryGroupRepository;

	@Nullable
	@Override
	public CategoryGroup convert(String idAsString) {
		UUID id;
		try {
			id = UUID.fromString(idAsString);
		} catch(IllegalArgumentException exception) {
			throw new ResourceNotFoundByConverterException();
		}

		return this.categoryGroupRepository.find(id).orElseThrow(ResourceNotFoundByConverterException::new);
	}

}

