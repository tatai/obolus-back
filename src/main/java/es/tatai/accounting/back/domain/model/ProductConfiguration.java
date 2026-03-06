package es.tatai.accounting.back.domain.model;

import java.util.UUID;

public record ProductConfiguration(UUID productId, String fileType, ProjectFileConfiguration fileConfiguration) {

}
