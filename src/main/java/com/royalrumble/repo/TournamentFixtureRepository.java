package com.royalrumble.repo;

import com.royalrumble.domain.TournamentFixture;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TournamentFixtureRepository extends JpaRepository<TournamentFixture, Long> {
    List<TournamentFixture> findByTournamentIdOrderByStageAscGroupNumberAscRoundNumberAscMatchOrderAsc(Long tournamentId);
    List<TournamentFixture> findByTournamentIdAndStageOrderByGroupNumberAscRoundNumberAscMatchOrderAsc(Long tournamentId, TournamentFixture.Stage stage);
}
