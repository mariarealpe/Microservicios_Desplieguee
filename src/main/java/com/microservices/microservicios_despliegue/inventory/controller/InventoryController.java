package com.microservices.microservicios_despliegue.inventory.controller;

import com.microservices.microservicios_despliegue.inventory.dto.InventoryRequest;
import com.microservices.microservicios_despliegue.inventory.model.InventoryItem;
import com.microservices.microservicios_despliegue.inventory.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @GetMapping
    public List<InventoryItem> findAll() {
        return service.findAll();
    }

    @GetMapping("/player/{playerId}")
    public List<InventoryItem> findByPlayer(@PathVariable UUID playerId) {
        return service.findByPlayer(playerId);
    }

    @GetMapping("/{id}")
    public InventoryItem findById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InventoryItem create(@Valid @RequestBody InventoryRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public InventoryItem update(@PathVariable UUID id, @Valid @RequestBody InventoryRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}

