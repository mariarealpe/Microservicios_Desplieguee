package com.microservices.microservicios_despliegue.game.service;

import com.microservices.microservicios_despliegue.common.ResourceNotFoundException;
import com.microservices.microservicios_despliegue.game.dto.GameRequest;
import com.microservices.microservicios_despliegue.game.model.Game;
import com.microservices.microservicios_despliegue.game.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class GameService {

    private final GameRepository repository;

    public GameService(GameRepository repository) {
        this.repository = repository;
    }

    public List<Game> findAll() {
        return repository.findAll();
    }

    public Game findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Juego %s no existe".formatted(id)));
    }

    public Game create(GameRequest request) {
        Game game = new Game(
                UUID.randomUUID(),
                request.title().trim(),
                request.genre().trim(),
                request.platform().trim(),
                request.releaseDate()
        );
        return repository.save(game);
    }

    public Game update(UUID id, GameRequest request) {
        Game current = findById(id);
        Game updated = new Game(
                current.id(),
                request.title().trim(),
                request.genre().trim(),
                request.platform().trim(),
                request.releaseDate()
        );
        return repository.save(updated);
    }

    public void delete(UUID id) {
        findById(id);
        repository.deleteById(id);
    }
}

