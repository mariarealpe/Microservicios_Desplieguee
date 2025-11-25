package com.microservices.microservicios_despliegue.player.repository;

import com.microservices.microservicios_despliegue.player.model.Player;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class InMemoryPlayerRepository implements PlayerRepository {

    private final ConcurrentMap<UUID, Player> store = new ConcurrentHashMap<>();

    @Override
    public List<Player> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Player> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Player save(Player player) {
        store.put(player.id(), player);
        return player;
    }

    @Override
    public void deleteById(UUID id) {
        store.remove(id);
    }
}

