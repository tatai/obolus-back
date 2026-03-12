package es.tatai.accounting.back.application.controller.category;

import es.tatai.accounting.back.application.validation.CategoryIsAvailable;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.Category;
import es.tatai.accounting.back.domain.model.CategoryGroup;
import es.tatai.accounting.back.domain.repository.CategoryRepository;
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
public class CategoryController {

	private final CategoryRepository categoryRepository;
	private final CategoryResponseMapper categoryResponseMapper;

	@GetMapping("/categories")
	public ResponseEntity<CategoryListResponse> list() {
		return ResponseEntity.ok(
			new CategoryListResponse(
				this.categoryRepository.findAll()
					.stream()
					.map(this.categoryResponseMapper::map)
					.toList()
			)
		);
	}

	@GetMapping("/category-groups/{id}/categories")
	public ResponseEntity<CategoryListResponse> listByCategoryGroup(@PathVariable("id") CategoryGroup categoryGroup) {
		return ResponseEntity.ok(
			new CategoryListResponse(
				this.categoryRepository.findAllByCategoryGroupId(categoryGroup.id())
					.stream()
					.map(this.categoryResponseMapper::map)
					.toList()
			)
		);
	}

	@GetMapping("/categories/{id}")
	public ResponseEntity<CategoryResponse> detail(@PathVariable("id") Category category) {
		return ResponseEntity.ok(this.categoryResponseMapper.map(category));
	}

	@PostMapping("/categories")
	public ResponseEntity<CategoryResponse> create(@RequestBody @Valid CategoryCreateRequest request) throws ResourceCreateException {
		return ResponseEntity.ok(this.categoryResponseMapper.map(this.categoryRepository.create(
			request.getName(),
			request.getCategoryGroupId()
		)));
	}

	@PutMapping("/categories/{id}")
	public ResponseEntity<CategoryResponse> update(
		@PathVariable("id") @CategoryIsAvailable UUID id,
		@RequestBody @Valid CategoryUpdateRequest request
	) throws ResourceUpdateException, ResourceNotAvailableException {
		return ResponseEntity.ok(
			this.categoryResponseMapper.map(
				this.categoryRepository.update(id, request.getName(), request.getCategoryGroupId())
			)
		);
	}

}

