package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.model.Place;
import es.tatai.obolus.back.domain.model.PlaceBuilder;
import es.tatai.obolus.back.infrastructure.entity.PlaceEntity;
import es.tatai.obolus.back.infrastructure.entity.PlaceEntityBuilder;
import es.tatai.tools.database_query.Repository;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LocalPlaceRepositoryHelperTest {

	@Nested
	class FindByLabel {

		@InjectMocks
		private LocalPlaceRepositoryHelper repositoryHelper;

		@Mock
		private Repository<PlaceEntity> placeRepository;

		@Mock
		private PlaceMapper placeMapper;

		@Test
		void given_label_then_load_entity() {
			this.repositoryHelper.findByLabel("::label::");

			verify(this.placeRepository).fetchOne(any(), eq(PlaceEntity.class));
		}

		@Test
		void given_label_when_entity_is_available_then_create_place() {
			when(this.placeRepository.fetchOne(any(), any()))
				.thenReturn(Optional.of(new PlaceEntityBuilder().build(5)));

			this.repositoryHelper.findByLabel("::label::");

			verify(this.placeMapper).map(new PlaceEntityBuilder().build(5));
		}

		@Test
		void given_entity_when_place_is_ready_then_return_it() {
			when(this.placeRepository.fetchOne(any(), any()))
				.thenReturn(Optional.of(new PlaceEntityBuilder().build(3)));
			when(this.placeMapper.map(any())).thenReturn(new PlaceBuilder().build(9));

			Optional<Place> place = this.repositoryHelper.findByLabel("::label::");

			assertEquals(Optional.of(new PlaceBuilder().build(9)), place);
		}

		@Test
		void given_label_when_entity_is_not_available_then_return_empty() {
			assertEquals(Optional.empty(), this.repositoryHelper.findByLabel("::label::"));
		}

	}



	@InjectMocks
	private LocalPlaceRepositoryHelper repositoryHelper;

	@Mock
	private Repository<PlaceEntity> placeRepository;

	@Mock
	private PlaceMapper placeMapper;

	@Test
	void given_input_then_load_entity() {
		this.repositoryHelper.find(FakeUuid.uuid(6));

		verify(this.placeRepository).fetchOne(any(), eq(PlaceEntity.class));
	}

	@Test
	void given_id_when_entity_is_available_then_create_place() {
		when(this.placeRepository.fetchOne(any(), any()))
			.thenReturn(Optional.of(new PlaceEntityBuilder().build(7)));

		this.repositoryHelper.find(FakeUuid.uuid(3));

		verify(this.placeMapper).map(new PlaceEntityBuilder().build(7));
	}

	@Test
	void given_entity_when_place_is_ready_then_return_it() {
		when(this.placeRepository.fetchOne(any(), any()))
			.thenReturn(Optional.of(new PlaceEntityBuilder().build(2)));
		when(this.placeMapper.map(any())).thenReturn(new PlaceBuilder().build(4));

		Optional<Place> place = this.repositoryHelper.find(FakeUuid.uuid(8));

		assertEquals(Optional.of(new PlaceBuilder().build(4)), place);
	}

	@Test
	void given_update_when_entity_is_not_available_then_return_empty() {
		assertEquals(Optional.empty(), this.repositoryHelper.find(FakeUuid.uuid(2)));
	}

}
