package es.tatai.accounting.back.domain.repository;

import es.tatai.accounting.back.domain.model.CategoryGroup;

import java.util.List;

public interface CategoryGroupRepository {

	List<CategoryGroup> findAll();

}

