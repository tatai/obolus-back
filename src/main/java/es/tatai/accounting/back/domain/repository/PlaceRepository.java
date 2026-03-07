package es.tatai.accounting.back.domain.repository;

import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.Place;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PlaceRepository {

	List<Place> findAll();

	Optional<Place> find(UUID id);

	Place create(String name, String label) throws ResourceCreateException;

	Place update(UUID id, String name, String label) throws ResourceUpdateException, ResourceNotAvailableException;

	boolean isValid(UUID id);

}
