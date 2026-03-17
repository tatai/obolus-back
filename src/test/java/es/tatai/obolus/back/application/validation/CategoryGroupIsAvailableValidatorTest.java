package es.tatai.obolus.back.application.validation;

import es.tatai.obolus.back.application.request.CategoryGroupOnRequest;
import es.tatai.obolus.back.domain.model.CategoryGroupBuilder;
import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryGroupIsAvailableValidatorTest {

	@InjectMocks
	private CategoryGroupIsAvailableValidator validator;

	@Test
	void given_value_when_it_is_null_then_return_valid() {
		assertTrue(this.validator.isValid(null, null));
	}

	@Test
	void given_value_when_its_content_is_null_then_return_valid() {
		assertTrue(this.validator.isValid(CategoryGroupOnRequest.setNull(), null));
	}

	@Test
	void given_value_when_its_content_is_invalid_then_return_invalid() {
		ConstraintValidatorContext.ConstraintViolationBuilder constraintViolationBuilder = mock(
			ConstraintValidatorContext.ConstraintViolationBuilder.class
		);
		ConstraintValidatorContext context = mock(ConstraintValidatorContext.class);
		when(context.buildConstraintViolationWithTemplate(any())).thenReturn(constraintViolationBuilder);

		assertFalse(this.validator.isValid(CategoryGroupOnRequest.invalid(), context));
		verify(context).disableDefaultConstraintViolation();
		verify(context).buildConstraintViolationWithTemplate("{invalidMessage}");
		verify(constraintViolationBuilder).addConstraintViolation();
	}

	@Test
	void given_value_when_its_content_is_unavailable_then_return_invalid() {
		ConstraintValidatorContext.ConstraintViolationBuilder constraintViolationBuilder = mock(
			ConstraintValidatorContext.ConstraintViolationBuilder.class
		);
		ConstraintValidatorContext context = mock(ConstraintValidatorContext.class);
		when(context.buildConstraintViolationWithTemplate(any())).thenReturn(constraintViolationBuilder);

		assertFalse(this.validator.isValid(CategoryGroupOnRequest.unavailable(), context));
		verify(context).disableDefaultConstraintViolation();
		verify(context).buildConstraintViolationWithTemplate("{unavailableMessage}");
		verify(constraintViolationBuilder).addConstraintViolation();
	}

	@Test
	void given_value_when_its_content_is_valid_then_return_valid() {
		assertTrue(this.validator.isValid(CategoryGroupOnRequest.available(new CategoryGroupBuilder().build(6)), null));
	}

}
