package es.tatai.accounting.back.application.controller.place;

import es.tatai.accounting.back.application.validation.PlaceIdIsAvailable;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.Place;
import es.tatai.accounting.back.domain.repository.PlaceRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class PlaceController {

	private final PlaceRepository placeRepository;
	private final PlaceResponseMapper placeResponseMapper;

	@GetMapping("/places")
	public ResponseEntity<PlaceListResponse> list() {
		return ResponseEntity.ok(
			new PlaceListResponse(
				this.placeRepository.findAll()
					.stream()
					.map(this.placeResponseMapper::map)
					.toList()
			)
		);
	}

	@GetMapping("/places/{id}")
	public ResponseEntity<PlaceResponse> detail(@PathVariable("id") Place place) {
		return ResponseEntity.ok(this.placeResponseMapper.map(place));
	}

	@PostMapping("/places")
	public ResponseEntity<PlaceResponse> create(@RequestBody @Valid PlaceCreateRequest request) throws ResourceCreateException {
		return ResponseEntity.ok(this.placeResponseMapper.map(this.placeRepository.create(
			request.getName(),
			request.getLabel()
		)));
	}

	@PutMapping("/places/{id}")
	public ResponseEntity<PlaceResponse> update(
		@PathVariable("id") @PlaceIdIsAvailable UUID id,
		@RequestBody @Valid PlaceUpdateRequest request
	) throws ResourceUpdateException, ResourceNotAvailableException {
		return ResponseEntity.ok(this.placeResponseMapper.map(this.placeRepository.update(
			id,
			request.getName(),
			request.getLabel()
		)));
	}

}
