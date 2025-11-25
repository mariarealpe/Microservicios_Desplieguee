package com.microservices.microservicios_despliegue.inventory.repository;

import com.microservices.microservicios_despliegue.inventory.model.InventoryItem;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InventoryRepository {
    List<InventoryItem> findAll();
    List<InventoryItem> findByPlayerId(UUID playerId);
    Optional<InventoryItem> findById(UUID id);
    InventoryItem save(InventoryItem item);
    void deleteById(UUID id);
}

