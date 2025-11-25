package com.microservices.microservicios_despliegue.inventory.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record InventoryItem(
        UUID id,
        UUID playerId,
        UUID gameId,
        InventoryStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}

