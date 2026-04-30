package com.pnc.gamestore.services;

import com.pnc.gamestore.exception.BusinessRuleException;
import com.pnc.gamestore.model.Game;
import com.pnc.gamestore.model.Reviews;
import com.pnc.gamestore.repositories.GameRepository;
import com.pnc.gamestore.repositories.ReviewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ReviewsService {

    @Autowired
    private ReviewsRepository reviewsRepository;

    @Autowired
    private GameRepository gameRepository;

    public List<Reviews> getAll() {
        return reviewsRepository.findAll();
    }

    public Reviews getById(UUID id) {
        return reviewsRepository.findById(id).orElse(null);
    }

    public List<Reviews> getByGameId(UUID gameId) {
        return reviewsRepository.findByGameId(gameId);
    }

    public Reviews create(Reviews review) {
        if (review.getUser() == null || review.getUser().isBlank()) {
            throw new BusinessRuleException("User is required");
        }
        if (review.getRating() == null) {
            throw new BusinessRuleException("Rating is required");
        }
        if (review.getGame() == null || review.getGame().getId() == null) {
            throw new BusinessRuleException("Game is required");
        }

        Game game = gameRepository.findById(review.getGame().getId())
                .orElseThrow(() -> new BusinessRuleException("Game not found"));

        reviewsRepository.findByGameIdAndUser(game.getId(), review.getUser()).ifPresent(r -> {
            throw new BusinessRuleException("User already reviewed this game");
        });

        review.setGame(game);
        return reviewsRepository.save(review);
    }

    public Reviews update(UUID id, Reviews updated) {
        Reviews existing = reviewsRepository.findById(id)
                .orElseThrow(BusinessRuleException::new);

        if (updated.getUser() == null || updated.getUser().isBlank()) {
            throw new BusinessRuleException("User is required");
        }
        if (updated.getRating() == null) {
            throw new BusinessRuleException("Rating is required");
        }

        if (!existing.getUser().equals(updated.getUser())) {
            reviewsRepository.findByGameIdAndUser(existing.getGame().getId(), updated.getUser()).ifPresent(r -> {
                throw new BusinessRuleException("User already reviewed this game");
            });
        }

        existing.setUser(updated.getUser());
        existing.setRating(updated.getRating());
        existing.setComment(updated.getComment());
        return reviewsRepository.save(existing);
    }

    public void delete(UUID id) {
        if (!reviewsRepository.existsById(id)) throw new BusinessRuleException();
        reviewsRepository.deleteById(id);
    }
}
