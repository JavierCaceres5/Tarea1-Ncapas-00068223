package com.pnc.gamestore.controllers;

import com.pnc.gamestore.model.Platforms;
import com.pnc.gamestore.services.PlatformsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/platforms")
public class PlatformsController {

    @Autowired
    private PlatformsService platformsService;

    @GetMapping
    public ResponseEntity<List<Platforms>> getAll() {
        return ResponseEntity.ok(platformsService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Platforms> getById(@PathVariable UUID id) {
        Platforms platform = platformsService.getById(id);
        return platform != null ? ResponseEntity.ok(platform) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Platforms> create(@RequestBody Platforms platform) {
        return ResponseEntity.ok(platformsService.create(platform));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Platforms> update(@PathVariable UUID id, @RequestBody Platforms platform) {
        return ResponseEntity.ok(platformsService.update(id, platform));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        platformsService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
