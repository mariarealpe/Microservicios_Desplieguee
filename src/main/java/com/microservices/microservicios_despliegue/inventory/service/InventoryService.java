package com.microservices.microservicios_despliegue.inventory.service;

import com.microservices.microservicios_despliegue.common.ResourceNotFoundException;
import com.microservices.microservicios_despliegue.inventory.dto.InventoryRequest;
import com.microservices.microservicios_despliegue.inventory.model.InventoryItem;
import com.microservices.microservicios_despliegue.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class InventoryService {

    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = repository;
    }

    public List<InventoryItem> findAll() {
        return repository.findAll();
    }

    public List<InventoryItem> findByPlayer(UUID playerId) {
        return repository.findByPlayerId(playerId);
    }

    public InventoryItem findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inventario %s no existe".formatted(id)));
    }

    public InventoryItem create(InventoryRequest request) {
        InventoryItem item = new InventoryItem(
                UUID.randomUUID(),
                request.playerId(),
                request.gameId(),
                request.status(),
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        return repository.save(item);
    }

    public InventoryItem update(UUID id, InventoryRequest request) {
        InventoryItem current = findById(id);
        InventoryItem updated = new InventoryItem(
                current.id(),
                request.playerId(),
                request.gameId(),
                request.status(),
                current.createdAt(),
                LocalDateTime.now()
        );
        return repository.save(updated);
    }

    public void delete(UUID id) {
        findById(id);
        repository.deleteById(id);
    }
}

