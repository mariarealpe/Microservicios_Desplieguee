package com.microservices.microservicios_despliegue.player.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PlayerRequest(
        @NotBlank(message = "El usuario es obligatorio")
        @Size(min = 3, max = 30, message = "El usuario debe tener entre 3 y 30 caracteres")
        String username,
        @Email(message = "Correo inválido")
        @NotBlank(message = "El correo es obligatorio")
        String email,
        @NotBlank(message = "La plataforma favorita es obligatoria")
        String favoritePlatform
) {
}

