package com.microservices.microservicios_despliegue.inventory.dto;

import com.microservices.microservicios_despliegue.inventory.model.InventoryStatus;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record InventoryRequest(
        @NotNull(message = "playerId es obligatorio")
        UUID playerId,
        @NotNull(message = "gameId es obligatorio")
        UUID gameId,
        @NotNull(message = "status es obligatorio")
        InventoryStatus status
) {
}

