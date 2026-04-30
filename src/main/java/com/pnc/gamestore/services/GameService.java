package com.pnc.gamestore.services;

import com.pnc.gamestore.exception.BusinessRuleException;
import com.pnc.gamestore.model.Game;
import com.pnc.gamestore.model.GameDetails;
import com.pnc.gamestore.model.Platforms;
import com.pnc.gamestore.model.enums.Classification;
import com.pnc.gamestore.model.enums.Genre;
import com.pnc.gamestore.repositories.GameRepository;
import com.pnc.gamestore.repositories.PlatformsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class GameService {

    @Autowired
    private GameRepository gameRepository;

    @Autowired
    private PlatformsRepository platformsRepository;

    public List<Game> getAll() {
        return gameRepository.findAll();
    }

    public Game getById(UUID id) {
        return gameRepository.findById(id).orElse(null);
    }

    public List<Game> findByGenre(Genre genre) {
        return gameRepository.findByGenresContaining(genre);
    }

    public List<Game> findByClassification(Classification classification) {
        return gameRepository.findByClassification(classification);
    }

    public Game createGame(Game game) {
        validateGameNotNull(game);

        if (gameRepository.findByName(game.getName()).isPresent()) {
            throw new BusinessRuleException("Game name already exists");
        }

        if (game.getPlatforms() == null || game.getPlatforms().isEmpty()) {
            throw new BusinessRuleException("Game must have at least one platform");
        }

        List<Platforms> resolvedPlatforms = resolvePlatforms(game.getPlatforms());

        long distinctCount = resolvedPlatforms.stream().map(Platforms::getId).distinct().count();
        if (distinctCount < resolvedPlatforms.size()) {
            throw new BusinessRuleException("Duplicate platform in game");
        }

        if (game.getClassification() == Classification.M) {
            boolean hasNintendo = resolvedPlatforms.stream()
                    .anyMatch(p -> p.getCompany() != null && p.getCompany().equalsIgnoreCase("nintendo"));
            if (hasNintendo) {
                throw new BusinessRuleException("M-rated games cannot be on Nintendo platforms");
            }
        }

        if (game.getDetails() != null) {
            validateDetails(game.getDetails());
            game.getDetails().setGame(game);
        }

        game.setPlatforms(resolvedPlatforms);
        return gameRepository.save(game);
    }

    public Game updateGame(UUID id, Game updated) {
        Game existing = gameRepository.findById(id)
                .orElseThrow(BusinessRuleException::new);

        validateGameNotNull(updated);

        gameRepository.findByName(updated.getName()).ifPresent(found -> {
            if (!found.getId().equals(id)) throw new BusinessRuleException("Game name already exists");
        });

        if (updated.getPlatforms() == null || updated.getPlatforms().isEmpty()) {
            throw new BusinessRuleException("Game must have at least one platform");
        }

        List<Platforms> resolvedPlatforms = resolvePlatforms(updated.getPlatforms());

        long distinctCount = resolvedPlatforms.stream().map(Platforms::getId).distinct().count();
        if (distinctCount < resolvedPlatforms.size()) {
            throw new BusinessRuleException("Duplicate platform in game");
        }

        if (updated.getClassification() == Classification.M) {
            boolean hasNintendo = resolvedPlatforms.stream()
                    .anyMatch(p -> p.getCompany() != null && p.getCompany().equalsIgnoreCase("nintendo"));
            if (hasNintendo) {
                throw new BusinessRuleException("M-rated games cannot be on Nintendo platforms");
            }
        }

        existing.setName(updated.getName());
        existing.setGenres(updated.getGenres());
        existing.setClassification(updated.getClassification());
        existing.setDev(updated.getDev());
        existing.setPlatforms(resolvedPlatforms);

        return gameRepository.save(existing);
    }

    public void deleteGame(UUID id) {
        if (!gameRepository.existsById(id)) throw new BusinessRuleException();
        gameRepository.deleteById(id);
    }

    private void validateGameNotNull(Game game) {
        if (game.getName() == null || game.getName().isBlank()) throw new BusinessRuleException("Name is required");
        if (game.getClassification() == null) throw new BusinessRuleException("Classification is required");
        if (game.getGenres() == null || game.getGenres().isEmpty()) throw new BusinessRuleException("At least one genre is required");
        if (game.getDev() == null || game.getDev().isBlank()) throw new BusinessRuleException("Developer is required");
    }

    private void validateDetails(GameDetails details) {
        if (details.getPublishYear() == null) throw new BusinessRuleException("Publish year is required");
        int currentYear = Year.now().getValue();
        if (details.getPublishYear() < 1975 || details.getPublishYear() > currentYear) {
            throw new BusinessRuleException("Publish year must be between 1975 and " + currentYear);
        }
    }

    private List<Platforms> resolvePlatforms(List<Platforms> platforms) {
        return platforms.stream()
                .map(p -> platformsRepository.findById(p.getId())
                        .orElseThrow(() -> new BusinessRuleException("Platform not found: " + p.getId())))
                .collect(Collectors.toList());
    }
}
