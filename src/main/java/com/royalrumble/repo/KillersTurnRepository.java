package com.royalrumble.repo;

import com.royalrumble.domain.KillersTurn;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KillersTurnRepository extends JpaRepository<KillersTurn, Long> {
    List<KillersTurn> findByTournamentIdOrderByTurnNumber(Long tournamentId);
}
