package es.tatai.obolus.back.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record Product(UUID id, String name, Account account, LocalDateTime createdAt) {

}

