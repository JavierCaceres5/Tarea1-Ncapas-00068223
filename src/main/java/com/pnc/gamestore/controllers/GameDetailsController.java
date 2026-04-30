package com.pnc.gamestore.controllers;

import com.pnc.gamestore.model.GameDetails;
import com.pnc.gamestore.services.GameDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/game-details")
public class GameDetailsController {

    @Autowired
    private GameDetailsService gameDetailsService;

    @GetMapping
    public ResponseEntity<List<GameDetails>> getAll() {
        return ResponseEntity.ok(gameDetailsService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GameDetails> getById(@PathVariable UUID id) {
        GameDetails details = gameDetailsService.getById(id);
        return details != null ? ResponseEntity.ok(details) : ResponseEntity.notFound().build();
    }

    @GetMapping("/game/{gameId}")
    public ResponseEntity<GameDetails> getByGameId(@PathVariable UUID gameId) {
        GameDetails details = gameDetailsService.getByGameId(gameId);
        return details != null ? ResponseEntity.ok(details) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<GameDetails> create(@RequestBody GameDetails details) {
        return ResponseEntity.ok(gameDetailsService.create(details));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GameDetails> update(@PathVariable UUID id, @RequestBody GameDetails details) {
        return ResponseEntity.ok(gameDetailsService.update(id, details));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        gameDetailsService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
