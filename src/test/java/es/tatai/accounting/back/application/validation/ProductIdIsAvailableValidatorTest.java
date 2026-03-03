package es.tatai.accounting.back.application.validation;

import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductIdIsAvailableValidatorTest {

	@InjectMocks
	private ProductIdIsAvailableValidator validator;

	@Mock
	private ProductRepository productRepository;

	@Test
	void given_null_input_then_return_true() {
		assertTrue(this.validator.isValid(null, null));
	}

	@Test
	void given_input_then_check_if_it_is_valid() {
		this.validator.isValid(FakeUuid.uuid(2), null);

		verify(this.productRepository).isValid(FakeUuid.uuid(2));
	}

	@Test
	void given_input_when_product_is_valid_then_return_true() {
		when(this.productRepository.isValid(any())).thenReturn(true);

		assertTrue(this.validator.isValid(FakeUuid.uuid(3), null));
	}

	@Test
	void given_input_when_product_is_not_valid_then_return_false() {
		when(this.productRepository.isValid(any())).thenReturn(false);

		assertFalse(this.validator.isValid(FakeUuid.uuid(6), null));
	}

}

