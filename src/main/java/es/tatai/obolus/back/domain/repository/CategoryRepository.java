package es.tatai.obolus.back.domain.repository;

import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Category;
import es.tatai.obolus.back.domain.model.CategoryGroup;
import es.tatai.obolus.back.domain.model.CategoryUpdateInput;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository {

	List<Category> findAll();

	List<Category> findAllByCategoryGroupId(UUID categoryGroupId);

	Optional<Category> find(UUID id);

	Optional<Category> findByLabel(String label);

	Category create(String name, CategoryGroup categoryGroup) throws ResourceCreateException;

	Category update(UUID id, CategoryUpdateInput input) throws ResourceUpdateException, ResourceNotAvailableException;

	boolean isValid(UUID id);

}

