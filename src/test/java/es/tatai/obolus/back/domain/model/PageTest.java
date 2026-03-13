package es.tatai.obolus.back.domain.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PageTest {

	@Test
	void given_input_then_store_values() {
		Page<String> page = new Page<>(
			List.of("::item-1::", "::item-2::"),
			3,
			10,
			95L
		);

		assertEquals(List.of("::item-1::", "::item-2::"), page.items());
		assertEquals(3, page.page());
		assertEquals(10, page.totalPages());
		assertEquals(95L, page.totalItems());
	}

}

