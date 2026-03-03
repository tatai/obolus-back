package es.tatai.accounting.back.application.request;

import com.fasterxml.jackson.core.JsonParser;
import es.tatai.accounting.back.domain.model.ProductBuilder;
import es.tatai.accounting.back.domain.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductOnRequestDeserializerTest {

	@InjectMocks
	private ProductOnRequestDeserializer deserializer;

	@Mock
	private JsonParser jsonParser;

	@Mock
	private ProductRepository productRepository;

	@Test
	void given_json_value_then_get_string() throws IOException {
		this.deserializer.deserialize(jsonParser, null);

		verify(this.jsonParser).getValueAsString();
	}

	@Test
	void given_json_value_when_it_is_not_a_string_then_expect_invalid() throws IOException {
		when(this.jsonParser.getValueAsString()).thenThrow(IOException.class);

		ProductOnRequest product = this.deserializer.deserialize(jsonParser, null);

		assertEquals(OnRequestStatus.INVALID, product.getStatus());
	}

	@Test
	void given_json_value_when_it_is_null_then_expect_null() throws IOException {
		when(this.jsonParser.getValueAsString()).thenReturn(null);

		ProductOnRequest product = this.deserializer.deserialize(jsonParser, null);

		assertEquals(OnRequestStatus.NULL, product.getStatus());
	}

	@Test
	void given_json_value_when_it_is_a_uuid_then_expect_invalid() throws IOException {
		when(this.jsonParser.getValueAsString()).thenReturn("::not-a-uuid::");

		ProductOnRequest product = this.deserializer.deserialize(jsonParser, null);

		assertEquals(OnRequestStatus.INVALID, product.getStatus());
	}

	@Test
	void given_json_value_when_it_is_a_uuid_then_load_product() throws IOException {
		when(this.jsonParser.getValueAsString()).thenReturn("9a0738bb-8b32-439f-a1ae-84aa9280f58b");

		this.deserializer.deserialize(jsonParser, null);

		verify(this.productRepository).find(UUID.fromString("9a0738bb-8b32-439f-a1ae-84aa9280f58b"));
	}

	@Test
	void given_uuid_when_product_is_available_then_return_it() throws IOException {
		when(this.jsonParser.getValueAsString()).thenReturn("42a3ba68-0a8e-43f6-b61f-aff013037ecd");
		when(this.productRepository.find(any())).thenReturn(Optional.of(new ProductBuilder().build(5)));

		ProductOnRequest product = this.deserializer.deserialize(jsonParser, null);

		assertEquals(OnRequestStatus.AVAILABLE, product.getStatus());
		assertEquals(new ProductBuilder().build(5), product.get());
	}

	@Test
	void given_uuid_when_product_is_not_available_then_expect_unavailable() throws IOException {
		when(this.jsonParser.getValueAsString()).thenReturn("1c8996bb-9225-4252-aa5f-3d2b74127de9");
		when(this.productRepository.find(any())).thenReturn(Optional.empty());

		ProductOnRequest product = this.deserializer.deserialize(jsonParser, null);

		assertEquals(OnRequestStatus.UNAVAILABLE, product.getStatus());
	}

}