package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class TransactionCategoryMonthTotalTest {

	@Test
	void given_values_then_return_them() {
		TransactionCategoryMonthTotal total = new TransactionCategoryMonthTotal(
			FakeUuid.uuid(6),
			2023,
			9,
			BigDecimal.valueOf(780.00)
		);

		assertEquals(FakeUuid.uuid(6), total.categoryId());
		assertEquals(2023, total.year());
		assertEquals(9, total.month());
		assertEquals(BigDecimal.valueOf(780.00), total.total());
	}

}
