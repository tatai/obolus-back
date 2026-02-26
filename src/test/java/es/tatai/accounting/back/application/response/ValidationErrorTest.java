package es.tatai.accounting.back.application.response;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ValidationErrorTest {

	@Test
	void given_values_then_return_them() {
		ValidationError validationError = new ValidationError(
			"::key::",
			Arrays.asList("::code-1::", "::code-2::", "::code-3::")
		);

		assertEquals("::key::", validationError.key());
		assertEquals(Arrays.asList("::code-1::", "::code-2::", "::code-3::"), validationError.codes());
	}

}
