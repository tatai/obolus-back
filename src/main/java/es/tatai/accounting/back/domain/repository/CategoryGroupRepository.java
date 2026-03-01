package es.tatai.accounting.back.domain.repository;

import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.CategoryGroup;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CategoryGroupRepository {

	List<CategoryGroup> findAll();

	Optional<CategoryGroup> find(UUID id);

	CategoryGroup create(String name) throws ResourceCreateException;

	CategoryGroup update(UUID id, String name) throws ResourceUpdateException, ResourceNotAvailableException;

	boolean isValid(UUID id);

}

