package es.tatai.obolus.back.domain.model;

import java.util.UUID;

public record CategoryUpdateInput(String name, UUID categoryGroupId, boolean expense) {

}
