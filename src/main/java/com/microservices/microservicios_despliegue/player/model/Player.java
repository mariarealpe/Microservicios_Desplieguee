package com.microservices.microservicios_despliegue.player.model;

import java.time.LocalDate;
import java.util.UUID;

public record Player(
        UUID id,
        String username,
        String email,
        LocalDate createdAt,
        String favoritePlatform
) {
}

