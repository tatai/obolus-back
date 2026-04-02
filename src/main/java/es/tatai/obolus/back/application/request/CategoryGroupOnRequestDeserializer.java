package es.tatai.obolus.back.application.request;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import es.tatai.obolus.back.domain.repository.CategoryGroupRepository;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.util.UUID;

import static java.util.Objects.isNull;

@RequiredArgsConstructor
public class CategoryGroupOnRequestDeserializer extends JsonDeserializer<CategoryGroupOnRequest> {

	private final CategoryGroupRepository categoryGroupRepository;

	@Override
	public CategoryGroupOnRequest deserialize(
		JsonParser jsonParser,
		DeserializationContext deserializationContext
	) throws IOException {
		String value;
		try {
			value = jsonParser.getValueAsString();
		} catch(IOException e) {
			return CategoryGroupOnRequest.invalid();
		}

		if(isNull(value)) {
			return CategoryGroupOnRequest.setNull();
		}

		UUID id;
		try {
			id = UUID.fromString(value);
		} catch(IllegalArgumentException e) {
			return CategoryGroupOnRequest.invalid();
		}

		return this.categoryGroupRepository.find(id)
			.map(CategoryGroupOnRequest::available)
			.orElse(CategoryGroupOnRequest.unavailable());
	}

}
