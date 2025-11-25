package com.microservices.microservicios_despliegue.inventory.repository;

import com.microservices.microservicios_despliegue.inventory.model.InventoryItem;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class InMemoryInventoryRepository implements InventoryRepository {

    private final ConcurrentMap<UUID, InventoryItem> store = new ConcurrentHashMap<>();

    @Override
    public List<InventoryItem> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<InventoryItem> findByPlayerId(UUID playerId) {
        return store.values().stream()
                .filter(item -> item.playerId().equals(playerId))
                .toList();
    }

    @Override
    public Optional<InventoryItem> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public InventoryItem save(InventoryItem item) {
        store.put(item.id(), item);
        return item;
    }

    @Override
    public void deleteById(UUID id) {
        store.remove(id);
    }
}

