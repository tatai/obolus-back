package es.tatai.obolus.back.domain.model;

import java.util.UUID;

public record ProductConfiguration(UUID productId, String fileType, ProjectFileConfiguration fileConfiguration) {

}
