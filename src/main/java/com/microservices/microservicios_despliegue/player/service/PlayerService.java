package com.microservices.microservicios_despliegue.player.service;

import com.microservices.microservicios_despliegue.common.ResourceNotFoundException;
import com.microservices.microservicios_despliegue.player.dto.PlayerRequest;
import com.microservices.microservicios_despliegue.player.model.Player;
import com.microservices.microservicios_despliegue.player.repository.PlayerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PlayerService {

    private final PlayerRepository repository;

    public PlayerService(PlayerRepository repository) {
        this.repository = repository;
    }

    public List<Player> findAll() {
        return repository.findAll();
    }

    public Player findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Jugador %s no existe".formatted(id)));
    }

    public Player create(PlayerRequest request) {
        Player player = new Player(
                UUID.randomUUID(),
                request.username().trim(),
                request.email().trim(),
                LocalDate.now(),
                request.favoritePlatform().trim()
        );
        return repository.save(player);
    }

    public Player update(UUID id, PlayerRequest request) {
        Player current = findById(id);
        Player updated = new Player(
                current.id(),
                request.username().trim(),
                request.email().trim(),
                current.createdAt(),
                request.favoritePlatform().trim()
        );
        return repository.save(updated);
    }

    public void delete(UUID id) {
        findById(id);
        repository.deleteById(id);
    }
}

