package com.microservices.microservicios_despliegue.game.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public record GameRequest(
        @NotBlank(message = "El título es obligatorio")
        String title,
        @NotBlank(message = "El género es obligatorio")
        String genre,
        @NotBlank(message = "La plataforma es obligatoria")
        String platform,
        @NotNull(message = "La fecha de lanzamiento es obligatoria")
        @PastOrPresent(message = "La fecha debe ser pasada o presente")
        LocalDate releaseDate
) {
}

