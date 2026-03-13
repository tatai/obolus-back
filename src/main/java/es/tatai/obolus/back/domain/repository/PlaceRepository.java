package es.tatai.obolus.back.domain.repository;

import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Place;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PlaceRepository {

	List<Place> findAll();

	Optional<Place> find(UUID id);

	Optional<Place> findByLabel(String label);

	Place create(String name) throws ResourceCreateException;

	Place update(UUID id, String name) throws ResourceUpdateException, ResourceNotAvailableException;

	boolean isValid(UUID id);

}
