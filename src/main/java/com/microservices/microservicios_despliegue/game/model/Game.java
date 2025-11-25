package com.microservices.microservicios_despliegue.game.model;

import java.time.LocalDate;
import java.util.UUID;

public record Game(
        UUID id,
        String title,
        String genre,
        String platform,
        LocalDate releaseDate
) {
}

