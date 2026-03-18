package es.tatai.obolus.back.domain.repository;

import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Product;
import es.tatai.obolus.back.domain.model.ProductConfiguration;
import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository {

	List<Product> findAll();

	Optional<Product> find(UUID id);

	Optional<ProductConfiguration> configuration(UUID id);

	Product create(String name, UUID accountId) throws ResourceCreateException;

	Product update(UUID id, String name, UUID accountId) throws ResourceUpdateException, ResourceNotAvailableException;

	ProductConfiguration updateConfiguration(
		UUID id,
		String fileType,
		ProjectFileConfiguration fileConfiguration
	) throws ResourceUpdateException, ResourceNotAvailableException;

	boolean isValid(UUID id);

}

