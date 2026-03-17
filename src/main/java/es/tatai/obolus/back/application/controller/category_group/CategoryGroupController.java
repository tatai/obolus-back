package es.tatai.obolus.back.application.controller.category_group;

import es.tatai.obolus.back.application.validation.CategoryGroupIdIsAvailable;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.CategoryGroup;
import es.tatai.obolus.back.domain.repository.CategoryGroupRepository;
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

@RequiredArgsConstructor
@RestController
public class CategoryGroupController {

	private final CategoryGroupRepository categoryGroupRepository;
	private final CategoryGroupResponseMapper categoryGroupResponseMapper;

	@GetMapping("/category-groups")
	public ResponseEntity<CategoryGroupListResponse> list() {
		return ResponseEntity.ok(
			new CategoryGroupListResponse(
				this.categoryGroupRepository.findAll()
					.stream()
					.map(this.categoryGroupResponseMapper::map)
					.toList()
			)
		);
	}

	@GetMapping("/category-groups/{id}")
	public ResponseEntity<CategoryGroupResponse> detail(@PathVariable("id") CategoryGroup categoryGroup) {
		return ResponseEntity.ok(this.categoryGroupResponseMapper.map(categoryGroup));
	}

	@PostMapping("/category-groups")
	public ResponseEntity<CategoryGroupResponse> create(@RequestBody @Valid CategoryGroupCreateRequest request) throws ResourceCreateException {
		return ResponseEntity.ok(this.categoryGroupResponseMapper.map(this.categoryGroupRepository.create(request.getName())));
	}

	@PutMapping("/category-groups/{id}")
	public ResponseEntity<CategoryGroupResponse> update(
		@PathVariable("id") @CategoryGroupIdIsAvailable UUID id,
		@RequestBody @Valid CategoryGroupUpdateRequest request
	) throws ResourceUpdateException, ResourceNotAvailableException {
		return ResponseEntity.ok(
			this.categoryGroupResponseMapper.map(
				this.categoryGroupRepository.update(id, request.getName())
			)
		);
	}

}

