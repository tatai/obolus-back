package es.tatai.accounting.back.domain.service.transaction_extractor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class AmountExtractorTest {

	@InjectMocks
	private AmountExtractor extractor;

	@Test
	void given_value_then_return_amount() {
		assertEquals(Optional.of(BigDecimal.valueOf(5.23)), this.extractor.extract("5.23"));
		assertEquals(Optional.of(BigDecimal.valueOf(-4.274)), this.extractor.extract("-4.274"));
	}

	@Test
	void given_value_when_decimal_separator_is_a_comma_then_parse_value() {
		assertEquals(Optional.of(BigDecimal.valueOf(593.23)), this.extractor.extract("593,23"));
		assertEquals(Optional.of(BigDecimal.valueOf(-31.422)), this.extractor.extract("-31,422"));
	}

	@Test
	void given_value_when_it_is_not_parseable_then_return_empty() {
		assertEquals(Optional.empty(), this.extractor.extract("abc"));
		assertEquals(Optional.empty(), this.extractor.extract("5,230.45"));
		assertEquals(Optional.empty(), this.extractor.extract("9.123,87"));
	}

}