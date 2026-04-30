package com.pnc.gamestore.controllers;

import com.pnc.gamestore.model.Reviews;
import com.pnc.gamestore.services.ReviewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/reviews")
public class ReviewsController {

    @Autowired
    private ReviewsService reviewsService;

    @GetMapping
    public ResponseEntity<List<Reviews>> getAll() {
        return ResponseEntity.ok(reviewsService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reviews> getById(@PathVariable UUID id) {
        Reviews review = reviewsService.getById(id);
        return review != null ? ResponseEntity.ok(review) : ResponseEntity.notFound().build();
    }

    @GetMapping("/game/{gameId}")
    public ResponseEntity<List<Reviews>> getByGameId(@PathVariable UUID gameId) {
        return ResponseEntity.ok(reviewsService.getByGameId(gameId));
    }

    @PostMapping
    public ResponseEntity<Reviews> create(@RequestBody Reviews review) {
        return ResponseEntity.ok(reviewsService.create(review));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reviews> update(@PathVariable UUID id, @RequestBody Reviews review) {
        return ResponseEntity.ok(reviewsService.update(id, review));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        reviewsService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
