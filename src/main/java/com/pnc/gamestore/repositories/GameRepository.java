package com.pnc.gamestore.repositories;

import com.pnc.gamestore.model.Game;
import com.pnc.gamestore.model.enums.Classification;
import com.pnc.gamestore.model.enums.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface GameRepository extends JpaRepository<Game, UUID> {
    Optional<Game> findByName(String name);
    List<Game> findByDev(String dev);
    List<Game> findByClassification(Classification classification);
    List<Game> findByGenresContaining(Genre genre);
}
