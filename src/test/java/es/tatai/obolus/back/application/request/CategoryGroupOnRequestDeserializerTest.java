package es.tatai.obolus.back.application.request;

import com.fasterxml.jackson.core.JsonParser;
import es.tatai.obolus.back.domain.model.CategoryGroupBuilder;
import es.tatai.obolus.back.domain.repository.CategoryGroupRepository;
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
class CategoryGroupOnRequestDeserializerTest {

	@InjectMocks
	private CategoryGroupOnRequestDeserializer deserializer;

	@Mock
	private JsonParser jsonParser;

	@Mock
	private CategoryGroupRepository categoryGroupRepository;

	@Test
	void given_json_value_then_get_string() throws IOException {
		this.deserializer.deserialize(jsonParser, null);

		verify(this.jsonParser).getValueAsString();
	}

	@Test
	void given_json_value_when_it_is_not_a_string_then_expect_invalid() throws IOException {
		when(this.jsonParser.getValueAsString()).thenThrow(IOException.class);

		CategoryGroupOnRequest categoryGroup = this.deserializer.deserialize(jsonParser, null);

		assertEquals(OnRequestStatus.INVALID, categoryGroup.getStatus());
	}

	@Test
	void given_json_value_when_it_is_null_then_expect_null() throws IOException {
		when(this.jsonParser.getValueAsString()).thenReturn(null);

		CategoryGroupOnRequest categoryGroup = this.deserializer.deserialize(jsonParser, null);

		assertEquals(OnRequestStatus.NULL, categoryGroup.getStatus());
	}

	@Test
	void given_json_value_when_it_is_not_a_uuid_then_expect_invalid() throws IOException {
		when(this.jsonParser.getValueAsString()).thenReturn("::not-a-uuid::");

		CategoryGroupOnRequest categoryGroup = this.deserializer.deserialize(jsonParser, null);

		assertEquals(OnRequestStatus.INVALID, categoryGroup.getStatus());
	}

	@Test
	void given_json_value_when_it_is_a_uuid_then_load_category_group() throws IOException {
		when(this.jsonParser.getValueAsString()).thenReturn("9a0738bb-8b32-439f-a1ae-84aa9280f58b");

		this.deserializer.deserialize(jsonParser, null);

		verify(this.categoryGroupRepository).find(UUID.fromString("9a0738bb-8b32-439f-a1ae-84aa9280f58b"));
	}

	@Test
	void given_uuid_when_category_group_is_available_then_return_it() throws IOException {
		when(this.jsonParser.getValueAsString()).thenReturn("42a3ba68-0a8e-43f6-b61f-aff013037ecd");
		when(this.categoryGroupRepository.find(any())).thenReturn(Optional.of(new CategoryGroupBuilder().build(4)));

		CategoryGroupOnRequest categoryGroup = this.deserializer.deserialize(jsonParser, null);

		assertEquals(OnRequestStatus.AVAILABLE, categoryGroup.getStatus());
		assertEquals(new CategoryGroupBuilder().build(4), categoryGroup.get());
	}

	@Test
	void given_uuid_when_category_group_is_not_available_then_expect_unavailable() throws IOException {
		when(this.jsonParser.getValueAsString()).thenReturn("1c8996bb-9225-4252-aa5f-3d2b74127de9");
		when(this.categoryGroupRepository.find(any())).thenReturn(Optional.empty());

		CategoryGroupOnRequest categoryGroup = this.deserializer.deserialize(jsonParser, null);

		assertEquals(OnRequestStatus.UNAVAILABLE, categoryGroup.getStatus());
	}

}
