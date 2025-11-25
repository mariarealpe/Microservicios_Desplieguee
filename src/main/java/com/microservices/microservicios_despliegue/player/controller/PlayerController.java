package com.microservices.microservicios_despliegue.player.controller;

import com.microservices.microservicios_despliegue.player.dto.PlayerRequest;
import com.microservices.microservicios_despliegue.player.model.Player;
import com.microservices.microservicios_despliegue.player.service.PlayerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/players")
public class PlayerController {

    private final PlayerService service;

    public PlayerController(PlayerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Player> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Player findById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Player create(@Valid @RequestBody PlayerRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public Player update(@PathVariable UUID id, @Valid @RequestBody PlayerRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}

