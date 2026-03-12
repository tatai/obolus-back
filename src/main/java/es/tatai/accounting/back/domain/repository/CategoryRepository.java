package es.tatai.accounting.back.domain.repository;

import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.Category;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository {

	List<Category> findAll();

	List<Category> findAllByCategoryGroupId(UUID categoryGroupId);

	Optional<Category> find(UUID id);

	Category create(String name, UUID categoryGroupId) throws ResourceCreateException;

	Category update(UUID id, String name, UUID categoryGroupId) throws ResourceUpdateException, ResourceNotAvailableException;

	boolean isValid(UUID id);

}

