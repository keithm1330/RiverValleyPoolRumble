package com.royalrumble.repo;
import com.royalrumble.domain.GameMatch; import java.util.List; import org.springframework.data.jpa.repository.JpaRepository;
public interface GameMatchRepository extends JpaRepository<GameMatch,Long> { List<GameMatch> findByTournamentIdOrderByStartedAt(Long tournamentId); }
