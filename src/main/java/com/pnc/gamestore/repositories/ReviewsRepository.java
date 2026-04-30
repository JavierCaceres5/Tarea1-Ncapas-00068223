package com.pnc.gamestore.repositories;

import com.pnc.gamestore.model.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ReviewsRepository extends JpaRepository<Reviews, UUID> {
    List<Reviews> findByGameId(UUID gameId);
    Optional<Reviews> findByGameIdAndUser(UUID gameId, String user);
}
