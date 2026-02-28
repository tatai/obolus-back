package es.tatai.accounting.back.domain.repository;

import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.model.Product;

import java.util.List;
import java.util.UUID;

public interface ProductRepository {

	List<Product> findAll();

	Product create(String name, UUID accountId) throws ResourceCreateException;

}

