package es.tatai.accounting.back.application.controller.category_group;

import es.tatai.accounting.back.domain.repository.CategoryGroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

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

}

