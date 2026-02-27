package es.tatai.accounting.back.domain.repository;

import es.tatai.accounting.back.domain.model.Product;

import java.util.List;

public interface ProductRepository {

	List<Product> findAll();

}

