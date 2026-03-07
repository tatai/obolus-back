package es.tatai.accounting.back.application.configuration.converter;

import es.tatai.accounting.back.application.exception.ResourceNotFoundByConverterException;
import es.tatai.accounting.back.domain.model.Place;
import es.tatai.accounting.back.domain.repository.PlaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.Nullable;

import java.util.UUID;

@Configuration
@RequiredArgsConstructor
public class PlaceConverter implements Converter<String, Place> {

	private final PlaceRepository placeRepository;

	@Nullable
	@Override
	public Place convert(String idAsString) {
		UUID id;
		try {
			id = UUID.fromString(idAsString);
		} catch(IllegalArgumentException exception) {
			throw new ResourceNotFoundByConverterException();
		}

		return this.placeRepository.find(id).orElseThrow(ResourceNotFoundByConverterException::new);
	}

}
