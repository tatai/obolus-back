package es.tatai.accounting.back.application.request;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import es.tatai.accounting.back.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.util.UUID;

import static java.util.Objects.isNull;

@RequiredArgsConstructor
public class ProductOnRequestDeserializer extends JsonDeserializer<ProductOnRequest> {

	private final ProductRepository productRepository;

	@Override
	public ProductOnRequest deserialize(
		JsonParser jsonParser,
		DeserializationContext deserializationContext
	) throws IOException, JacksonException {
		String value;
		try {
			value = jsonParser.getValueAsString();
		} catch(IOException e) {
			return ProductOnRequest.invalid();
		}

		if(isNull(value)) {
			return ProductOnRequest.setNull();
		}

		UUID id;
		try {
			id = UUID.fromString(value);
		} catch(IllegalArgumentException e) {
			return ProductOnRequest.invalid();
		}

		return this.productRepository.find(id).map(ProductOnRequest::available).orElse(ProductOnRequest.unavailable());
	}

}
