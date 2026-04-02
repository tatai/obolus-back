package es.tatai.obolus.back.application.controller.category;

import es.tatai.obolus.back.application.validation.CategoryIsAvailable;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Category;
import es.tatai.obolus.back.domain.model.CategoryGroup;
import es.tatai.obolus.back.domain.model.CategoryUpdateInput;
import es.tatai.obolus.back.domain.repository.CategoryRepository;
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
			request.getCategoryGroup().get()
		)));
	}

	@PutMapping("/categories/{id}")
	public ResponseEntity<CategoryResponse> update(
		@PathVariable("id") @CategoryIsAvailable UUID id,
		@RequestBody @Valid CategoryUpdateRequest request
	) throws ResourceUpdateException, ResourceNotAvailableException {
		return ResponseEntity.ok(
			this.categoryResponseMapper.map(
				this.categoryRepository.update(
					id, new CategoryUpdateInput(
						request.getName(),
						request.getCategoryGroup().get().id(),
						request.getExpense()
					)
				)
			)
		);
	}

}

