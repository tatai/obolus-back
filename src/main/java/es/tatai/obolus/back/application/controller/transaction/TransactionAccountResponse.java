package es.tatai.obolus.back.application.controller.transaction;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

public record TransactionAccountResponse(@JsonProperty("id") UUID id, @JsonProperty("name") String name) {
}
