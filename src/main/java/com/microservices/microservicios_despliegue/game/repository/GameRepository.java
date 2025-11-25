package com.microservices.microservicios_despliegue.game.repository;

import com.microservices.microservicios_despliegue.game.model.Game;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface GameRepository {
    List<Game> findAll();
    Optional<Game> findById(UUID id);
    Game save(Game game);
    void deleteById(UUID id);
}

