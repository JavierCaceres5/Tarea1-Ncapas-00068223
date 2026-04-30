package com.pnc.gamestore.services;

import com.pnc.gamestore.exception.BusinessRuleException;
import com.pnc.gamestore.model.Game;
import com.pnc.gamestore.model.GameDetails;
import com.pnc.gamestore.repositories.GameDetailsRepository;
import com.pnc.gamestore.repositories.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;
import java.util.UUID;

@Service
public class GameDetailsService {

    @Autowired
    private GameDetailsRepository gameDetailsRepository;

    @Autowired
    private GameRepository gameRepository;

    public List<GameDetails> getAll() {
        return gameDetailsRepository.findAll();
    }

    public GameDetails getById(UUID id) {
        return gameDetailsRepository.findById(id).orElse(null);
    }

    public GameDetails getByGameId(UUID gameId) {
        return gameDetailsRepository.findByGameId(gameId).orElse(null);
    }

    public GameDetails create(GameDetails details) {
        validateDetails(details);

        Game game = gameRepository.findById(details.getGame().getId())
                .orElseThrow(() -> new BusinessRuleException("Game not found"));

        gameDetailsRepository.findByGameId(game.getId()).ifPresent(d -> {
            throw new BusinessRuleException("Game already has details");
        });

        details.setGame(game);
        return gameDetailsRepository.save(details);
    }

    public GameDetails update(UUID id, GameDetails updated) {
        GameDetails existing = gameDetailsRepository.findById(id)
                .orElseThrow(BusinessRuleException::new);

        validateDetails(updated);

        existing.setAbout(updated.getAbout());
        existing.setPublishYear(updated.getPublishYear());
        return gameDetailsRepository.save(existing);
    }

    public void delete(UUID id) {
        if (!gameDetailsRepository.existsById(id)) throw new BusinessRuleException();
        gameDetailsRepository.deleteById(id);
    }

    private void validateDetails(GameDetails details) {
        if (details.getPublishYear() == null) {
            throw new BusinessRuleException("Publish year is required");
        }
        int currentYear = Year.now().getValue();
        if (details.getPublishYear() < 1975 || details.getPublishYear() > currentYear) {
            throw new BusinessRuleException("Publish year must be between 1975 and " + currentYear);
        }
        if (details.getGame() == null || details.getGame().getId() == null) {
            throw new BusinessRuleException("Game is required");
        }
    }
}
