package es.tatai.accounting.back.application.configuration.converter;

import es.tatai.accounting.back.application.exception.ResourceNotFoundByConverterException;
import es.tatai.accounting.back.domain.model.Product;
import es.tatai.accounting.back.domain.model.ProductBuilder;
import es.tatai.accounting.back.domain.repository.ProductRepository;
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
class ProductConverterTest {

	@InjectMocks
	private ProductConverter converter;

	@Mock
	private ProductRepository productRepository;

	@Test
	void given_id_when_does_not_have_valid_format_then_expect_error() {
		assertThrows(
			ResourceNotFoundByConverterException.class,
			() -> this.converter.convert("::invalid-uuid::")
		);
	}

	@Test
	void given_id_then_load_resource() {
		when(this.productRepository.find(any())).thenReturn(Optional.of(new ProductBuilder().build(5)));

		this.converter.convert("c7a1d3e9-5f42-4b8a-9c6d-2e1f0a3b5c7d");

		verify(this.productRepository).find(UUID.fromString("c7a1d3e9-5f42-4b8a-9c6d-2e1f0a3b5c7d"));
	}

	@Test
	void given_id_when_resource_is_available_then_return_it() {
		when(this.productRepository.find(any())).thenReturn(Optional.of(new ProductBuilder().build(2)));

		Product product = this.converter.convert("e8b2c4f6-7a3d-4e9f-b1c5-8d6e2f4a0b9c");

		assertEquals(new ProductBuilder().build(2), product);
	}

	@Test
	void given_id_when_resource_is_not_available_then_expect_error() {
		when(this.productRepository.find(any())).thenReturn(Optional.empty());

		assertThrows(
			ResourceNotFoundByConverterException.class,
			() -> this.converter.convert("a9d5e7c3-1b4f-4a8e-c2d6-9f0e3a7b5c1d")
		);
	}

}


