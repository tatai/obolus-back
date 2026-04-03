package es.tatai.obolus.back.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class MerchantFilterTest {

	@Test
	void given_values_then_return_them() {
		MerchantFilter filter = new MerchantFilter(Optional.of("::name::"));

		assertEquals(Optional.of("::name::"), filter.name());
	}

}
