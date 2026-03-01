package es.tatai.accounting.back.application.configuration.converter;

import es.tatai.accounting.back.application.exception.ResourceNotFoundByConverterException;
import es.tatai.accounting.back.domain.model.Category;
import es.tatai.accounting.back.domain.model.CategoryBuilder;
import es.tatai.accounting.back.domain.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoryConverterTest {

	@InjectMocks
	private CategoryConverter converter;

	@Mock
	private CategoryRepository categoryRepository;

	@Test
	void given_id_when_does_not_have_valid_format_then_expect_error() {
		assertThrows(
			ResourceNotFoundByConverterException.class,
			() -> this.converter.convert("::invalid-uuid::")
		);
	}

	@Test
	void given_id_then_load_resource() {
		when(this.categoryRepository.find(any())).thenReturn(Optional.of(new CategoryBuilder().build(5)));

		this.converter.convert("4d6e2aa6-ea78-45d0-ac56-5ad6598ba98f");

		verify(this.categoryRepository).find(UUID.fromString("4d6e2aa6-ea78-45d0-ac56-5ad6598ba98f"));
	}

	@Test
	void given_id_when_resource_is_available_then_return_it() {
		when(this.categoryRepository.find(any())).thenReturn(Optional.of(new CategoryBuilder().build(2)));

		Category category = this.converter.convert("7dbacdd0-4ec7-43e7-bd31-b19081873537");

		assertEquals(new CategoryBuilder().build(2), category);
	}

	@Test
	void given_id_when_resource_is_not_available_then_expect_error() {
		when(this.categoryRepository.find(any())).thenReturn(Optional.empty());

		assertThrows(
			ResourceNotFoundByConverterException.class,
			() -> this.converter.convert("20b8d841-d8dd-4cd8-886a-eb00c74b3df2")
		);
	}

}

