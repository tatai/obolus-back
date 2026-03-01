package es.tatai.accounting.back.application.configuration.converter;

import es.tatai.accounting.back.application.exception.ResourceNotFoundByConverterException;
import es.tatai.accounting.back.domain.model.CategoryGroup;
import es.tatai.accounting.back.domain.model.CategoryGroupBuilder;
import es.tatai.accounting.back.domain.repository.CategoryGroupRepository;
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
class CategoryGroupConverterTest {

	@InjectMocks
	private CategoryGroupConverter converter;

	@Mock
	private CategoryGroupRepository categoryGroupRepository;

	@Test
	void given_id_when_does_not_have_valid_format_then_expect_error() {
		assertThrows(
			ResourceNotFoundByConverterException.class,
			() -> this.converter.convert("::invalid-uuid::")
		);
	}

	@Test
	void given_id_then_load_resource() {
		when(this.categoryGroupRepository.find(any())).thenReturn(Optional.of(new CategoryGroupBuilder().build(5)));

		this.converter.convert("c5d620c0-021d-4764-af81-bf20b5c33c10");

		verify(this.categoryGroupRepository).find(UUID.fromString("c5d620c0-021d-4764-af81-bf20b5c33c10"));
	}

	@Test
	void given_id_when_resource_is_available_then_return_it() {
		when(this.categoryGroupRepository.find(any())).thenReturn(Optional.of(new CategoryGroupBuilder().build(2)));

		CategoryGroup categoryGroup = this.converter.convert("a78032f0-55fd-4eb9-91f6-632e8534252d");

		assertEquals(new CategoryGroupBuilder().build(2), categoryGroup);
	}

	@Test
	void given_id_when_resource_is_not_available_then_expect_error() {
		when(this.categoryGroupRepository.find(any())).thenReturn(Optional.empty());

		assertThrows(
			ResourceNotFoundByConverterException.class,
			() -> this.converter.convert("7ef5a722-3e76-4899-a391-ad17367630ad")
		);
	}

}

