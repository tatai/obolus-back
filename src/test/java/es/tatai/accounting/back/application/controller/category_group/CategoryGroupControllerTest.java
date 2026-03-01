package es.tatai.accounting.back.application.controller.category_group;

import es.tatai.accounting.back.domain.model.CategoryGroupBuilder;
import es.tatai.accounting.back.domain.repository.CategoryGroupRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoryGroupControllerTest {

	@InjectMocks
	private CategoryGroupController controller;

	@Mock
	private CategoryGroupRepository categoryGroupRepository;

	@Mock
	private CategoryGroupResponseMapper categoryGroupResponseMapper;

	@Test
	void given_request_then_load_category_groups() {
		this.controller.list();

		verify(this.categoryGroupRepository).findAll();
	}

	@Test
	void given_request_when_category_groups_are_loaded_then_map_them() {
		when(this.categoryGroupRepository.findAll())
			.thenReturn(Arrays.asList(
				new CategoryGroupBuilder().build(8),
				new CategoryGroupBuilder().build(6)
			));

		this.controller.list();

		verify(this.categoryGroupResponseMapper).map(new CategoryGroupBuilder().build(8));
		verify(this.categoryGroupResponseMapper).map(new CategoryGroupBuilder().build(6));
	}

	@Test
	void given_request_when_category_groups_are_available_then_return_them() {
		when(this.categoryGroupRepository.findAll())
			.thenReturn(new CategoryGroupBuilder().buildList(2));
		when(this.categoryGroupResponseMapper.map(any()))
			.thenReturn(new CategoryGroupResponseBuilder().build(8))
			.thenReturn(new CategoryGroupResponseBuilder().build(6));

		ResponseEntity<CategoryGroupListResponse> response = this.controller.list();

		assertEquals(200, response.getStatusCode().value());
		assertEquals(
			new CategoryGroupListResponse(
				Arrays.asList(
					new CategoryGroupResponseBuilder().build(8),
					new CategoryGroupResponseBuilder().build(6)
				)
			),
			response.getBody()
		);
	}

}

