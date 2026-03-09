package es.tatai.accounting.back.application.controller.place;

import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.PlaceBuilder;
import es.tatai.accounting.back.domain.repository.PlaceRepository;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PlaceControllerTest {

	@Nested
	class ListPlaces {
		@InjectMocks
		private PlaceController controller;

		@Mock
		private PlaceRepository placeRepository;

		@Mock
		private PlaceResponseMapper placeResponseMapper;

		@Test
		void given_request_then_load_places() {
			this.controller.list();

			verify(this.placeRepository).findAll();
		}

		@Test
		void given_request_when_places_are_loaded_then_map_them() {
			when(this.placeRepository.findAll())
				.thenReturn(Arrays.asList(
					new PlaceBuilder().build(8),
					new PlaceBuilder().build(6)
				));

			this.controller.list();

			verify(this.placeResponseMapper).map(new PlaceBuilder().build(8));
			verify(this.placeResponseMapper).map(new PlaceBuilder().build(6));
		}

		@Test
		void given_request_when_places_are_available_then_return_them() {
			when(this.placeRepository.findAll())
				.thenReturn(new PlaceBuilder().buildList(2));
			when(this.placeResponseMapper.map(any()))
				.thenReturn(new PlaceResponseBuilder().build(8))
				.thenReturn(new PlaceResponseBuilder().build(6));

			ResponseEntity<PlaceListResponse> response = this.controller.list();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new PlaceListResponse(
					Arrays.asList(
						new PlaceResponseBuilder().build(8),
						new PlaceResponseBuilder().build(6)
					)
				),
				response.getBody()
			);
		}
	}

	@Nested
	class Detail {

		@InjectMocks
		private PlaceController controller;

		@Mock
		private PlaceResponseMapper placeResponseMapper;

		@Test
		void given_place_then_map_it() {
			this.controller.detail(new PlaceBuilder().build(8));

			verify(this.placeResponseMapper).map(new PlaceBuilder().build(8));
		}

		@Test
		void given_place_then_return_data() {
			when(this.placeResponseMapper.map(any())).thenReturn(new PlaceResponseBuilder().build(5));

			ResponseEntity<PlaceResponse> response = this.controller.detail(new PlaceBuilder().build(8));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new PlaceResponseBuilder().build(5), response.getBody());
		}
	}

	@Nested
	class Create {

		@InjectMocks
		private PlaceController controller;

		@Mock
		private PlaceRepository placeRepository;

		@Mock
		private PlaceResponseMapper placeResponseMapper;

		@Test
		void given_request_then_create_place() throws ResourceCreateException {
			when(this.placeRepository.create(any(), any())).thenReturn(new PlaceBuilder().build(2));

			this.controller.create(new PlaceCreateRequest().setName("::name::").setLabel("::label::"));

			verify(this.placeRepository).create("::name::", "::label::");
		}

		@Test
		void given_request_when_place_is_created_then_map_it() throws ResourceCreateException {
			when(this.placeRepository.create(any(), any())).thenReturn(new PlaceBuilder().build(7));

			this.controller.create(new PlaceCreateRequestBuilder().build(6));

			verify(this.placeResponseMapper).map(new PlaceBuilder().build(7));
		}

		@Test
		void given_request_when_place_is_ready_then_return_it() throws ResourceCreateException {
			when(this.placeRepository.create(any(), any())).thenReturn(new PlaceBuilder().build(2));
			when(this.placeResponseMapper.map(any())).thenReturn(new PlaceResponseBuilder().build(5));

			ResponseEntity<PlaceResponse> response = this.controller.create(new PlaceCreateRequestBuilder().build(6));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new PlaceResponseBuilder().build(5), response.getBody());
		}

		@Test
		void given_request_when_place_creation_throws_error_then_expect_error() throws ResourceCreateException {
			when(this.placeRepository.create(any(), any())).thenThrow(ResourceCreateException.class);

			assertThrows(
				ResourceCreateException.class,
				() -> this.controller.create(new PlaceCreateRequestBuilder().build(6))
			);
		}
	}

	@Nested
	class Update {

		@InjectMocks
		private PlaceController controller;

		@Mock
		private PlaceRepository placeRepository;

		@Mock
		private PlaceResponseMapper placeResponseMapper;

		@Test
		void given_request_then_update_place() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.placeRepository.update(any(), any(), any())).thenReturn(new PlaceBuilder().build(5));

			this.controller.update(
				FakeUuid.uuid(3),
				new PlaceUpdateRequest().setName("::name::").setLabel("::label::")
			);

			verify(this.placeRepository).update(FakeUuid.uuid(3), "::name::", "::label::");
		}

		@Test
		void given_request_when_place_is_updated_then_map_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.placeRepository.update(any(), any(), any())).thenReturn(new PlaceBuilder().build(7));

			this.controller.update(FakeUuid.uuid(3), new PlaceUpdateRequestBuilder().build(3));

			verify(this.placeResponseMapper).map(new PlaceBuilder().build(7));
		}

		@Test
		void given_request_when_place_is_updated_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.placeRepository.update(any(), any(), any())).thenReturn(new PlaceBuilder().build(7));
			when(this.placeResponseMapper.map(any())).thenReturn(new PlaceResponseBuilder().build(5));

			ResponseEntity<PlaceResponse> response = this.controller.update(
				FakeUuid.uuid(3),
				new PlaceUpdateRequestBuilder().build(3)
			);

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new PlaceResponseBuilder().build(5), response.getBody());
		}

		@Test
		void given_request_when_place_update_throws_error_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.placeRepository.update(any(), any(), any())).thenThrow(ResourceUpdateException.class);

			assertThrows(
				ResourceUpdateException.class,
				() -> this.controller.update(FakeUuid.uuid(8), new PlaceUpdateRequestBuilder().build(4))
			);
		}

		@Test
		void given_request_when_place_is_not_available_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.placeRepository.update(any(), any(), any())).thenThrow(ResourceNotAvailableException.class);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.controller.update(FakeUuid.uuid(6), new PlaceUpdateRequestBuilder().build(2))
			);
		}
	}

}
