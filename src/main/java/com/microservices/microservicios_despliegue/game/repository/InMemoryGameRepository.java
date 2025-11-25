package com.microservices.microservicios_despliegue.game.repository;

import com.microservices.microservicios_despliegue.game.model.Game;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class InMemoryGameRepository implements GameRepository {

    private final ConcurrentMap<UUID, Game> store = new ConcurrentHashMap<>();

    @Override
    public List<Game> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Game> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Game save(Game game) {
        store.put(game.id(), game);
        return game;
    }

    @Override
    public void deleteById(UUID id) {
        store.remove(id);
    }
}

