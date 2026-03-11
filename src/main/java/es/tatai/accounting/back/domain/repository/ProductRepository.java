package es.tatai.accounting.back.domain.repository;

import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.Product;
import es.tatai.accounting.back.domain.model.ProductConfiguration;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository {

	List<Product> findAll();

	Optional<Product> find(UUID id);

	Optional<ProductConfiguration> configuration(UUID id);

	Product create(String name, UUID accountId) throws ResourceCreateException;

	Product update(UUID id, String name, UUID accountId) throws ResourceUpdateException, ResourceNotAvailableException;

	boolean isValid(UUID id);

}

